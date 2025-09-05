package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Role;
import com.example.studentmanagement.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping
    public String listRoles(Model model) {
        List<Role> roles = roleRepository.findAll();
        model.addAttribute("roles", roles);
        return "roles";
    }

    @GetMapping("/create")
    public String createRoleForm(Model model) {
        model.addAttribute("role", new Role());
        return "create_role";
    }

    @PostMapping("/create")
    public String createRole(@ModelAttribute Role role) {
        roleRepository.save(role);
        return "redirect:/roles";
    }

    @GetMapping("/edit/{id}")
    public String editRoleForm(@PathVariable Long id, Model model) {
        Role role = roleRepository.findById(id).orElse(null);
        if (role != null) {
            model.addAttribute("role", role);
            return "edit_role";
        }
        return "redirect:/roles";
    }

    @PostMapping("/edit/{id}")
    public String editRole(@PathVariable Long id, @ModelAttribute Role role) {
        role.setId(id);
        roleRepository.save(role);
        return "redirect:/roles";
    }

    @GetMapping("/delete/{id}")
    public String deleteRole(@PathVariable Long id) {
        roleRepository.deleteById(id);
        return "redirect:/roles";
    }
}
