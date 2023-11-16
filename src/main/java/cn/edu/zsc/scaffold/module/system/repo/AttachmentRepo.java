package cn.edu.zsc.scaffold.module.system.repo;

import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 附件Repo
 *
 * @author pengzheng
 */

public interface AttachmentRepo extends JpaRepository<Attachment, String> {

}
