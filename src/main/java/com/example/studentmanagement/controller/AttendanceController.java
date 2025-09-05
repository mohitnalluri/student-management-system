package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Attendance;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.AttendanceRepository;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/all")
    public String listAttendance(Model model) {
        List<Attendance> attendances = attendanceRepository.findAll();
        model.addAttribute("attendanceList", attendances);
        return "attendance";
    }

    @GetMapping("/new")
    public String createAttendanceForm(Model model) {
        model.addAttribute("attendance", new Attendance());
        List<Student> students = studentRepository.findAll();
        model.addAttribute("students", students);
        return "create_attendance";
    }

    @PostMapping("/save")
    public String createAttendance(@ModelAttribute Attendance attendance) {
        attendanceRepository.save(attendance);
        return "redirect:/attendance/all";
    }

    @GetMapping("/edit/{id}")
    public String editAttendanceForm(@PathVariable Long id, Model model) {
        Attendance attendance = attendanceRepository.findById(id).orElse(null);
        if (attendance != null) {
            model.addAttribute("attendance", attendance);
            List<Student> students = studentRepository.findAll();
            model.addAttribute("students", students);
            return "edit_attendance";
        }
        return "redirect:/attendance/all";
    }

    @PostMapping("/edit/{id}")
    public String editAttendance(@PathVariable Long id, @ModelAttribute Attendance attendance) {
        attendance.setId(id);
        attendanceRepository.save(attendance);
        return "redirect:/attendance/all";
    }

    @GetMapping("/delete/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        attendanceRepository.deleteById(id);
        return "redirect:/attendance/all";
    }
}
