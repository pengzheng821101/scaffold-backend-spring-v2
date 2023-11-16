package cn.edu.zsc.scaffold.module.supervise.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * 系统监控信息
 *
 * @author pengzheng
 */
@Setter
@Getter
public class Monitor {

    /**
     * 系统信息
     */
    public Sys sys;

    /**
     * CPU信息
     */
    public Cpu cpu;

    /**
     * 内存信息
     */
    public Memory memory;

    /**
     * 交换分区信息
     */
    public Swap swap;

    /**
     * 硬盘信息
     */
    public Disk disk;

    /**
     * 时间
     */
    public LocalDateTime time;

    /**
     * 系统信息
     */
    public static final class Sys {
        /**
         * 操作系统
         */
        public String os;
        /**
         * 运行天数
         */
        public String day;
        /**
         * IP地址
         */
        public String ip;
    }

    /**
     * Cpu信息
     */
    public static final class Cpu {
        /**
         * CPU名称
         */
        public String name;
        /**
         * 物理CPU数量
         */
        public String physicalPackageCount;
        /**
         * 物理CPU核心数量
         */
        public String physicalProcessorCount;
        /**
         * 逻辑CPU核心数量（线程数）
         */
        public String logicalProcessorCount;
        /**
         * CPU使用率
         */
        public String usageRate;
        /**
         * CPU空闲率
         */
        public String idle;
    }

    /**
     * 内存信息
     */
    public static final class Memory {
        /**
         * 内存大小
         */
        public String total;
        /**
         * 内存可用大小
         */
        public String available;
        /**
         * 内存已用大小
         */
        public String used;
        /**
         * 内存使用率
         */
        public String usageRate;
    }

    /**
     * 交换区信息
     */
    public static final class Swap {
        /**
         * 交换区大小
         */
        public String total;
        /**
         * 交换区可用大小
         */
        public String available;
        /**
         * 交换区已用大小
         */
        public String used;
        /**
         * 交换区使用率
         */
        public String usageRate;
    }

    /**
     * 硬盘信息
     */
    public static final class Disk {
        /**
         * 硬盘大小
         */
        public String total;
        /**
         * 硬盘可用大小
         */
        public String available;
        /**
         * 硬盘已用大小
         */
        public String used;
        /**
         * 硬盘使用率
         */
        public String usageRate;
    }
}
