package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import ra.com.model.Task;
import ra.com.model.dto.TaskDtoCreate;
import ra.com.model.dto.TaskDtoUpdate;
import ra.com.repository.TaskRepository;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private UploadService uploadService;

    @Transactional
    public List<Task> findAll(int page, int pageSize, String search) {
        return taskRepository.findAll(page, pageSize, search);
    }

    @Transactional
    public boolean save(TaskDtoCreate taskDtoCreate, Errors errors) {
        boolean isExists = taskRepository.checkExistTaskName(taskDtoCreate.getTask_name());
        if (isExists) {
            errors.rejectValue("task_name", "duplicate", "Tên công việc đã tồn tại");
            return false;
        } else {
            Task task = new Task();
            task.setTask_id(task.getTask_id());
            task.setTask_name(taskDtoCreate.getTask_name());
            task.setAssignee_name(taskDtoCreate.getAssignee_name());
            task.setDue_date(taskDtoCreate.getDue_date());
            task.setPriority(taskDtoCreate.getPriority());
            task.setAttachment_url(uploadService.uploadFile(taskDtoCreate.getAttachment_url()));
            task.setDescription(taskDtoCreate.getDescription());
            task.setStatus((byte) 1);
            taskRepository.save(task);
            return true;
        }

    }

    @Transactional
    public Task findTaskById(int task_id) {
        return taskRepository.findById(task_id);
    }

    @Transactional
    public TaskDtoUpdate convertTaskToTaskDtoUpdate(int task_id) {
        Task task = taskRepository.findById(task_id);
        return TaskDtoUpdate.builder()
                .task_id(task.getTask_id())
                .task_name(task.getTask_name())
                .assignee_name(task.getAssignee_name())
                .due_date(task.getDue_date())
                .priority(task.getPriority())
                .description(task.getDescription())
                .status(task.getStatus())
                .build();
    }
    @Transactional
    public boolean updateTask(TaskDtoUpdate taskDtoUpdate, Errors errors) {
        boolean isExists = taskRepository.checkExistTaskNameUpdate(taskDtoUpdate.getTask_name(),taskDtoUpdate.getTask_id());
        if (isExists) {
            errors.rejectValue("task_name", "duplicate", "Tên công việc đã tồn tại");
            return false;
        }
        String imageUrlUpdate;
        if (taskDtoUpdate.getAttachment_url() != null &&  !taskDtoUpdate.getAttachment_url().isEmpty()) {
            imageUrlUpdate = uploadService.uploadFile(taskDtoUpdate.getAttachment_url());
        }else{
            imageUrlUpdate = taskDtoUpdate.getOldTaskUrl();
        }
        Task task = new Task();
        task.setTask_id(taskDtoUpdate.getTask_id()); ;
        task.setTask_name(taskDtoUpdate.getTask_name());
        task.setAssignee_name(taskDtoUpdate.getAssignee_name());
        task.setDue_date(taskDtoUpdate.getDue_date());
        task.setPriority(taskDtoUpdate.getPriority());
        task.setAttachment_url(imageUrlUpdate);
        task.setDescription(taskDtoUpdate.getDescription());
        task.setStatus((task.getStatus()));
        taskRepository.updateTask(task);
        return true;
    }
    @Transactional
    public boolean deleteTaskById(int task_id) {
        return taskRepository.deleteById(task_id);
    }
    public Long count(String search) {
        return taskRepository.count(search);
    }
}
