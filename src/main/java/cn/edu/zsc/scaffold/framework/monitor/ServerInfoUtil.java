package cn.edu.zsc.scaffold.framework.monitor;

import cn.hutool.core.date.BetweenFormatter;
import cn.hutool.core.date.DateUtil;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.hardware.VirtualMemory;
import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;
import oshi.software.os.OperatingSystem;
import oshi.util.FormatUtil;
import oshi.util.Util;

import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;

/**
 * @author pengzheng
 */
public class ServerInfoUtil {

    private static final String WIN = "win";
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public static ServerInfo serverInfo() {
        ServerInfo serverInfo = new ServerInfo();
        try {
            SystemInfo si = new SystemInfo();
            OperatingSystem os = si.getOperatingSystem();
            HardwareAbstractionLayer hal = si.getHardware();
            // 系统信息
            serverInfo.sys = sysInfo(os);
            // cpu 信息
            serverInfo.cpu = cpuInfo(hal.getProcessor());
            // 内存信息
            serverInfo.memory = memoryInfo(hal.getMemory());
            // 交换区信息
            serverInfo.swap = swapInfo(hal.getMemory());
            // 磁盘
            serverInfo.disk = diskInfo(os);
            serverInfo.time = LocalDateTime.now();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return serverInfo;
    }

    /**
     * 获取系统信息: 系统、运行天数、系统IP
     *
     * @param os 操作系统信息
     * @return 系统信息
     */
    private static ServerInfo.Sys sysInfo(OperatingSystem os) {
        ServerInfo.Sys sys = new ServerInfo.Sys();
        // jvm 运行时间
        long time = ManagementFactory.getRuntimeMXBean().getStartTime();
        Date date = new Date(time);
        // 计算项目运行时间
        String formatBetween = DateUtil.formatBetween(date, new Date(), BetweenFormatter.Level.DAY);
        // 系统信息
        sys.os = os.toString();
        sys.day = formatBetween;
        sys.ip = getLocalIp();
        return sys;
    }

    /**
     * 获取CPU相关信息
     *
     * @param processor CPU
     * @return CPU信息
     */
    private static ServerInfo.Cpu cpuInfo(CentralProcessor processor) {
        ServerInfo.Cpu cpu = new ServerInfo.Cpu();
        cpu.name = processor.getProcessorIdentifier().getName();
        cpu.physicalPackageCount = processor.getPhysicalPackageCount() + "个物理CPU";
        cpu.physicalProcessorCount = processor.getPhysicalProcessorCount() + "个物理核心";
        cpu.logicalProcessorCount = processor.getLogicalProcessorCount() + "个逻辑核心";
        // CPU信息
        long[] prevTicks = processor.getSystemCpuLoadTicks();
        // 等待1秒...
        Util.sleep(1000);
        long[] ticks = processor.getSystemCpuLoadTicks();
        long user = ticks[CentralProcessor.TickType.USER.getIndex()] - prevTicks[CentralProcessor.TickType.USER.getIndex()];
        long nice = ticks[CentralProcessor.TickType.NICE.getIndex()] - prevTicks[CentralProcessor.TickType.NICE.getIndex()];
        long sys = ticks[CentralProcessor.TickType.SYSTEM.getIndex()] - prevTicks[CentralProcessor.TickType.SYSTEM.getIndex()];
        long idle = ticks[CentralProcessor.TickType.IDLE.getIndex()] - prevTicks[CentralProcessor.TickType.IDLE.getIndex()];
        long ioWait = ticks[CentralProcessor.TickType.IOWAIT.getIndex()] - prevTicks[CentralProcessor.TickType.IOWAIT.getIndex()];
        long irq = ticks[CentralProcessor.TickType.IRQ.getIndex()] - prevTicks[CentralProcessor.TickType.IRQ.getIndex()];
        long softIRQ = ticks[CentralProcessor.TickType.SOFTIRQ.getIndex()] - prevTicks[CentralProcessor.TickType.SOFTIRQ.getIndex()];
        long steal = ticks[CentralProcessor.TickType.STEAL.getIndex()] - prevTicks[CentralProcessor.TickType.STEAL.getIndex()];
        long totalCpu = user + nice + sys + idle + ioWait + irq + softIRQ + steal;
        cpu.usageRate = df.format(100d * user / totalCpu + 100d * sys / totalCpu);
        cpu.idle = df.format(100d * idle / totalCpu);
        return cpu;
    }

    /**
     * 获取内存信息
     *
     * @param globalMemory 内存
     * @return 内存信息
     */
    private static ServerInfo.Memory memoryInfo(GlobalMemory globalMemory) {
        ServerInfo.Memory memory = new ServerInfo.Memory();
        memory.total = FormatUtil.formatBytes(globalMemory.getTotal());
        memory.available = FormatUtil.formatBytes(globalMemory.getAvailable());
        memory.used = FormatUtil.formatBytes(globalMemory.getTotal() - globalMemory.getAvailable());
        memory.usageRate = df.format((globalMemory.getTotal() - globalMemory.getAvailable()) / (double) globalMemory.getTotal() * 100);
        return memory;
    }

    /**
     * 获取交换区信息
     *
     * @param globalMemory 内存
     * @return 交换分区信息
     */
    private static ServerInfo.Swap swapInfo(GlobalMemory globalMemory) {
        ServerInfo.Swap swap = new ServerInfo.Swap();
        VirtualMemory virtualMemory = globalMemory.getVirtualMemory();
        long total = virtualMemory.getSwapTotal();
        long used = virtualMemory.getSwapUsed();
        swap.total = FormatUtil.formatBytes(total);
        swap.used = FormatUtil.formatBytes(used);
        swap.available = FormatUtil.formatBytes(total - used);
        swap.usageRate = used == 0 ? "0" : df.format(used / (double) total * 100);
        return swap;
    }

    /**
     * 获取磁盘信息
     *
     * @return /
     */
    private static ServerInfo.Disk diskInfo(OperatingSystem os) {
        ServerInfo.Disk disk = new ServerInfo.Disk();
        FileSystem fileSystem = os.getFileSystem();
        List<OSFileStore> fsArray = fileSystem.getFileStores();
        String osName = System.getProperty("os.name");
        long available = 0, total = 0;
        for (OSFileStore fs : fsArray) {
            // windows 需要将所有磁盘分区累加，linux 和 mac 直接累加会出现磁盘重复的问题，待修复
            if (osName.toLowerCase().startsWith(WIN)) {
                available += fs.getUsableSpace();
                total += fs.getTotalSpace();
            } else {
                available = fs.getUsableSpace();
                total = fs.getTotalSpace();
                break;
            }
        }
        long used = total - available;
        disk.total = FormatUtil.formatBytes(used);
        disk.available = FormatUtil.formatBytes(available);
        disk.used = FormatUtil.formatBytes(used);
        disk.usageRate = total == 0 ? "0" : df.format(used / (double) total * 100);
        return disk;
    }

    /**
     * 获取本机IP
     *
     * @return IP地址
     */
    public static String getLocalIp() {
        try {
            InetAddress candidateAddress = null;
            // 遍历所有的网络接口
            for (Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces(); interfaces.hasMoreElements(); ) {
                NetworkInterface anInterface = interfaces.nextElement();
                // 在所有的接口下再遍历IP
                for (Enumeration<InetAddress> inetAddresses = anInterface.getInetAddresses(); inetAddresses.hasMoreElements(); ) {
                    InetAddress inetAddr = inetAddresses.nextElement();
                    // 排除loopback类型地址
                    if (!inetAddr.isLoopbackAddress()) {
                        if (inetAddr.isSiteLocalAddress()) {
                            // 如果是site-local地址，就是它了
                            return inetAddr.getHostAddress();
                        } else if (candidateAddress == null) {
                            // site-local类型的地址未被发现，先记录候选地址
                            candidateAddress = inetAddr;
                        }
                    }
                }
            }
            if (candidateAddress != null) {
                return candidateAddress.getHostAddress();
            }
            // 如果没有发现 non-loopback地址.只能用最次选的方案
            InetAddress jdkSuppliedAddress = InetAddress.getLocalHost();
            if (jdkSuppliedAddress == null) {
                return "";
            }
            return jdkSuppliedAddress.getHostAddress();
        } catch (Exception e) {
            return "";
        }
    }

}
