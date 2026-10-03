package com.novosiga.novosiga.controller;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import com.novosiga.novosiga.model.Aluno;
import com.novosiga.novosiga.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

@Controller
@RequestMapping("/relatorios")
public class RelatorioController {

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private SpringTemplateEngine templateEngine;

    @GetMapping("/alunos")
    public String relatorios(Model model) {
        List<Aluno> alunos = alunoService.findAll();
        model.addAttribute("alunos", alunos);
        return "/relatorio/relatorioAlunos";
    }

    @GetMapping("/alunos/pdf")
    public void gerarPdf(HttpServletResponse response) throws IOException {
        List<Aluno> alunos = alunoService.findAll();
        Context context =  new Context();
        context.setVariable("alunos", alunos);

        String html = templateEngine.process("relatorio/relatorioAlunosPdf", context);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=relatorioAlunos.pdf");

        try (OutputStream os = response.getOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(html, null);
            builder.toStream(os);
            builder.run();
        }
    }
}
