package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.com.model.Task;
import ra.com.model.dto.TaskDtoCreate;
import ra.com.model.dto.TaskDtoUpdate;
import ra.com.service.TaskService;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public String findAll(Model model) {
        List<Task> tasks = taskService.findAll();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @GetMapping("/add")
    public String showModelAdd(Model model) {
        model.addAttribute("task", new Task());
        return "newTask";
    }

    @PostMapping("/add")
    public String addTask(@Valid @ModelAttribute("task") TaskDtoCreate taskDtoCreate, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("task", taskDtoCreate);
            return "newTask";
        }
        boolean result = taskService.save(taskDtoCreate, bindingResult);
        if (bindingResult.hasErrors()) {
            model.addAttribute("task", taskDtoCreate);
            return "newTask";
        }
        if (result) {
            redirectAttributes.addFlashAttribute("message", "Thêm công việc thành công");
            return "redirect:/tasks";
        } else {
            redirectAttributes.addFlashAttribute("message", "Thêm công việc thất bại");
            return "newTask";
        }
    }

    @GetMapping("/edit/{id}")
    public String showModelEdit(Model model, @PathVariable("id") int task_id) {
        Task oldTask = taskService.findTaskById(task_id);
        model.addAttribute("oldTaskUrl", oldTask.getAttachment_url());
        model.addAttribute("task", taskService.convertTaskToTaskDtoUpdate(task_id));
        return "updateTask";
    }

    @PostMapping("/edit/{id}")
    public String updateTask(@Valid @ModelAttribute("task") TaskDtoUpdate taskDtoUpdate, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("task", taskDtoUpdate);
            return "updateTask";
        }
        boolean result = taskService.updateTask(taskDtoUpdate, bindingResult);
        if (bindingResult.hasErrors()) {
            model.addAttribute("task", taskDtoUpdate);
            return "updateTask";
        }
        if (result) {
            redirectAttributes.addFlashAttribute("message", "Cập nhật công việc thành công");
            return "redirect:/tasks";
        } else {
            redirectAttributes.addFlashAttribute("message", "Cập nhật công việc thất bại");
            return "redirect:/tasks";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteTaskById(@PathVariable("id") int task_id, RedirectAttributes redirectAttributes) {
            boolean result = taskService.deleteTaskById(task_id);
            if (result) {
                redirectAttributes.addFlashAttribute("message", "Xóa công việc thành công");
                return "redirect:/tasks";
            } else {
                redirectAttributes.addFlashAttribute("message", "Xóa công việc thất bại");
                return "redirect:/tasks";
            }
        }
    }

