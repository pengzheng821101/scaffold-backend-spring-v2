package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.framework.monitor.ServerInfo;
import cn.edu.zsc.scaffold.framework.monitor.ServerInfoUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 系统监控Controller
 *
 * @author pengzheng
 */
@RestController
@RequestMapping("/api/rest/monitor")
public class MonitorController {

    /**
     * 查询服务器实时状态 hasAuthority('MONITOR_QUERY')
     *
     * @return 状态数据
     */
    @GetMapping("server")
    @PreAuthorize("hasAuthority('MONITOR_QUERY')")
    public ServerInfo serverInfo() {
        return ServerInfoUtil.serverInfo();
    }
}
