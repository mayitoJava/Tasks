package TaskManager.project.Controller;

import TaskManager.project.JPA.Task;
import TaskManager.project.Service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
@RequestMapping("/tasks")
public class TaskWebController {
    private final TaskService service;
    public TaskWebController(TaskService service) {
        this.service = service;
    }
    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tasks", service.getAll());
        return "tasks"; // HTML
    }
    // FORM NUEVO
    @GetMapping("/new")
    public String nueva(Model model) {
        model.addAttribute("task", new Task());
        return "form";
    }
    // GUARDAR
    @PostMapping("/save")
    public String guardar(@ModelAttribute Task task) {
        service.save(task);
        return "redirect:/tasks";
    }
    // EDITAR
    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("task", service.getById(id));
        return "form";
    }
    // ELIMINAR
    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/tasks";
    }
}
