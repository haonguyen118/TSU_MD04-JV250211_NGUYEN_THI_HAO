package ra.com.model.dto;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class TaskDtoUpdate {
    private int task_id;
    @NotBlank(message = "Tên công việc không được để trống")
    private String task_name;
    @NotBlank(message = "Tên người thực hiện không được để trống")
    private String assignee_name;
    @NotNull(message = "Ngày hết hạn không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date due_date;
    @NotBlank(message = "Mức độ ưu tiên không được để trống")
    private String priority;
    private MultipartFile attachment_url;
    @NotBlank(message = "Mô tả công việc không được để trống")
    private String oldTaskUrl;
    private String description;
    private byte status;
}
