package ra.com.model;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int task_id;
    @Column(columnDefinition = "varchar(100)", nullable = false, unique = true)
    private String task_name;
    @Column(columnDefinition = "varchar(100)", nullable = false)
    private String assignee_name;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "Date", nullable = false)
    private Date due_date;
    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String priority;
    @Column(nullable = false)
    private String attachment_url;
    @Column(nullable = false)
    private String description;
    @Column(columnDefinition = "tinyint default(1)",nullable = false)
    private byte status;
}
