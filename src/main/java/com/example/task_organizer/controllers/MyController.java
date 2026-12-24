package com.example.task_organizer.controllers;

import com.example.task_organizer.entity.Task;

import com.example.task_organizer.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class MyController {
    @Autowired
    TaskService taskService;

    public MyController(TaskService taskService) {
        this.taskService = taskService;
    }

    @RequestMapping("/index")
    public String index(Model model){
        Task task=new Task();
        model.addAttribute("task",task);

        List<Task> taskList=taskService.taskList();
        model.addAttribute("taskList",taskList);
        return "index";
    }
    @RequestMapping("/tasksubmit")
    public String tasksubmit(@Valid @ModelAttribute("task") Task task,
                             BindingResult result, RedirectAttributes redirectAttributes, Model model){
        if(result.hasErrors())
            return "index";
        else{
            taskService.addTask(task);
            redirectAttributes.addFlashAttribute("add_msg","Task added successfully");
        }
        return "redirect:/index";
    }
    @RequestMapping("/deletetask/{id}")
    public String deletetask(@PathVariable String id, RedirectAttributes redirectAttributes){
        int Id=Integer.parseInt(id);
        taskService.deleteTask(Id);
        redirectAttributes.addFlashAttribute("delete_msg","Task deleted successfully");
        return "redirect:/index";
    }
    @RequestMapping("/updatetask/{id}")
    public String updatetask(@PathVariable String id,Model model){
        Task task=taskService.findTaskById(Integer.parseInt(id));
        model.addAttribute("updatetask",task);
        return "updatetask";
    }
    @RequestMapping("/updatetasksubmit")
    public String updatetasksubmit(@Valid @ModelAttribute("updatetask") Task task,BindingResult result,
                                   RedirectAttributes redirectAttributes){
        if(result.hasErrors()) {
            return "updatetask";
        }
        else {
            taskService.updateTask(task, task.getId());
            redirectAttributes.addFlashAttribute("update_msg", "Task updated successfully");
        }
        return "redirect:/index";
    }
}
