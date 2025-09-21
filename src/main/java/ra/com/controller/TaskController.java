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
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public String findAll(Model model, @RequestParam(name = "page", defaultValue = "1") int page, @RequestParam(name = "size", defaultValue = "5") int size, @RequestParam(name = "search", required = false) String search) {
        List<Task> tasks = taskService.findAll(page, size, search);
        Long total = taskService.count(search);
        int totalPage = (int) Math.ceil(total /(double) size);
        List<Integer> pageList = new ArrayList<>();
        for (int i = 0; i < totalPage; i++) {
            pageList.add(i+1);
        }
        model.addAttribute("tasks", tasks);
        model.addAttribute("pageList", pageList);
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("search", search);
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
    public String showModelEdit(Model model, @PathVariable("id") int task_id, RedirectAttributes redirectAttributes) {
        Task oldTask = taskService.findTaskById(task_id);
        if (oldTask != null && oldTask.getStatus() == 0 || oldTask.getStatus() == 2) {
            redirectAttributes.addFlashAttribute("message", "Công việc đã bị hủy hoặc đã  hoàn thành nên không thể cập nhật");
            return "redirect:/tasks";
        } else {
            model.addAttribute("oldTaskUrl", oldTask.getAttachment_url());
            model.addAttribute("task", taskService.convertTaskToTaskDtoUpdate(task_id));
            return "updateTask";
        }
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
            Task task = taskService.findTaskById(task_id);
            if (task != null) {
                if(task.getStatus() == 1){
                    redirectAttributes.addFlashAttribute("message", "Công việc đang thực hiện, không thể xóa");
                }else {
                    boolean result = taskService.deleteTaskById(task_id);
                    if (result) {
                        redirectAttributes.addFlashAttribute("message", "Xóa công việc thành công");
                        return "redirect:/tasks";
                    } else {
                        redirectAttributes.addFlashAttribute("message", "Xóa công việc thất bại");
                        return "redirect:/tasks";
                    }
                }

            }else {
                redirectAttributes.addFlashAttribute("message", "Công việc  không tồn tại");
            }
            return "redirect:/tasks";
        }
    }

