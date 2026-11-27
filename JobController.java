
package com.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;
import com.jobportal.model.Job;
import com.jobportal.service.JobService;

@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public String viewJobs(Model model) {
        model.addAttribute("jobs", jobService.getAllJobs());
        return "jobs";
    }

    @GetMapping("/add")
    public String addJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "add-job";
    }

    @PostMapping("/save")
    public String saveJob(@ModelAttribute Job job) {
        jobService.saveJob(job);
        return "redirect:/jobs";
    }

@GetMapping("/edit/{id}")
public String editJob(@PathVariable Long id, Model model) {

    Job job = jobService.getJobById(id);

    if (job == null) {
        return "redirect:/jobs";
    }

    model.addAttribute("job", job);
    return "edit-job";
}

@PostMapping("/update/{id}")
public String updateJob(
        @PathVariable Long id,
        @ModelAttribute Job job) {

    job.setId(id);
    jobService.saveJob(job);

    return "redirect:/jobs";
}
@GetMapping("/delete/{id}")
public String deleteJob(@PathVariable Long id) {
    jobService.deleteJob(id);
    return "redirect:/jobs";
}

}
