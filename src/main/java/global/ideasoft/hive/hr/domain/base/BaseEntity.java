package global.ideasoft.hive.hr.domain.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {

    @Column(name = "created_by", length = 50)
    public String createdBy;
    @Column(name = "created_at")
    public LocalDateTime createdAt;

    @Column(name = "updated_by", length = 50)
    public String updatedBy;
    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @Column(name = "is_deleted")
    public Boolean isDeleted = false;

    @Version
    private Long version;

    @Column(name = "tenant_id")
    private Integer tenantId;

    public void Delete() {
        this.isDeleted = true;
    }
}
