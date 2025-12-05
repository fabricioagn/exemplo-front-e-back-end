package com.example.demospring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demospring.model.Aluno;
import com.example.demospring.model.Classe;
import com.example.demospring.model.Funcionario;
import com.example.demospring.model.Professor;
import com.example.demospring.repository.AlunoRepository;
import com.example.demospring.repository.ClasseRepository;
import com.example.demospring.repository.FuncionarioRepository;

@Controller
public class EscolaController {

    private final AlunoRepository alunoRepository;
    private final ClasseRepository classeRepository;
    private final FuncionarioRepository funcionarioRepository;

    // Construtor
    public EscolaController(AlunoRepository alunoRepository, ClasseRepository classeRepository, FuncionarioRepository funcionarioRepository) {
        this.alunoRepository = alunoRepository;
        this.classeRepository = classeRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    // =======================
    // INDEX
    // =======================  
    @GetMapping("/escola/index")
    public String getIndex(@RequestParam(value = "erro", required = false) String erro, Model model) {
    model.addAttribute("alunos", alunoRepository.findAll());
    model.addAttribute("classes", classeRepository.findAll());
    model.addAttribute("professores", funcionarioRepository.findAll());
    model.addAttribute("selectedClassId", 0);
    model.addAttribute("erro", erro);
    return "escola/index";
    }

    // =======================
    // ALUNO
    // =======================
    @GetMapping("/alunos/new")
    public String showAddAlunoForm(Model model) {
        model.addAttribute("aluno", new Aluno());
        return "escola/add-aluno";
    }

    @PostMapping("/alunos/store")
    public String addAluno(@ModelAttribute Aluno aluno, Model model) {
        if (alunoRepository.existsById(aluno.getCpf())) {
        // Exibir uma mensagem de erro
            model.addAttribute("erro", "CPF já cadastrado!");
            return "escola/add-aluno";
        }
        alunoRepository.save(aluno);
        return "redirect:/escola/index";
    }

    // Editar aluno
    @GetMapping("/alunos/edit/{cpf}")
    public String editAluno(@PathVariable String cpf, Model model) {
        Aluno aluno = alunoRepository.findById(cpf)
                .orElseThrow(() -> new IllegalArgumentException("Aluno inválido: " + cpf));
        model.addAttribute("aluno", aluno);
        return "escola/edit-aluno";
    }

    @PostMapping("/alunos/update/{cpf}")
    public String updateAluno(@PathVariable String cpf, @ModelAttribute Aluno aluno) {
        aluno.setCpf(cpf);
        alunoRepository.save(aluno);
        return "redirect:/escola/index";
    }

    // Excluir aluno
    @GetMapping("/alunos/delete/{cpf}")
    public String deleteAluno(@PathVariable String cpf) {
        alunoRepository.deleteById(cpf);
        return "redirect:/escola/index";
    }

    // =======================
    // CLASSE
    // =======================
    @GetMapping("/classes/new")
    public String showAddClasseForm(Model model) {
        model.addAttribute("classe", new Classe());
        return "escola/add-classe";
    }

    @PostMapping("/classes/store")
    public String addClasse(@ModelAttribute Classe classe) {
        classeRepository.save(classe);
        return "redirect:/escola/index";
    }

    // Editar classe
    @GetMapping("/classes/edit/{id}")
    public String editClasse(@PathVariable Long id, Model model) {
        Classe classe = classeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Classe inválida: " + id));
        model.addAttribute("classe", classe);
        return "escola/edit-classe";
    }

    @PostMapping("/classes/update/{id}")
    public String updateClasse(@PathVariable Long id, @ModelAttribute Classe classe) {
        classe.setId(id);
        classeRepository.save(classe);
        return "redirect:/escola/index";
    }

    // Excluir classe
    @GetMapping("/classes/delete/{id}")
    public String deleteClasse(@PathVariable Long id) {
        classeRepository.deleteById(id);
        return "redirect:/escola/index";
    }

    // =======================
    // PROFESSOR
    // =======================
    @GetMapping("/professores/new")
    public String showAddProfessorForm(Model model) {
        model.addAttribute("professor", new Professor());
        return "escola/add-professor";
    }

    @PostMapping("/professores/store")
    public String addProfessor(@ModelAttribute Professor professor, Model model) {
        if (funcionarioRepository.existsById(professor.getCpf())) {
        // Exibir uma mensagem de erro
            model.addAttribute("erro", "CPF já cadastrado!");
            return "escola/add-professor";
        }
    funcionarioRepository.save(professor);
    return "redirect:/escola/index";
    }

    // Editar professor
    @GetMapping("/professores/edit/{cpf}")
    public String editProfessor(@PathVariable String cpf, Model model) {
        Funcionario funcionario = funcionarioRepository.findById(cpf)
                .orElseThrow(() -> new IllegalArgumentException("Professor inválido: " + cpf));

        if (funcionario instanceof Professor) {
            model.addAttribute("professor", (Professor) funcionario);
            return "escola/edit-professor";
        }
        return "redirect:/escola/index";
    }

    @PostMapping("/professores/update/{cpf}")
    public String updateProfessor(@PathVariable String cpf, @ModelAttribute Professor professor) {
        professor.setCpf(cpf);
        funcionarioRepository.save(professor);
        return "redirect:/escola/index";
    }

    // Excluir professor
    @GetMapping("/professores/delete/{cpf}")
    public String deleteProfessor(@PathVariable String cpf) {
        funcionarioRepository.deleteById(cpf);
        return "redirect:/escola/index";
    }

    // =======================
    // RELACIONAMENTOS
    // =======================

   // Adicionar aluno a classe (usa request params)
    @PostMapping("/classes/add-aluno")
    public String addAlunoToClasse(@RequestParam("class_id") Long classId,
                                @RequestParam("aluno_cpf") String alunoCpf) {

        Classe classe = classeRepository.findById(classId)
            .orElseThrow(() -> new IllegalArgumentException("Classe inválida: " + classId));
        Aluno aluno = alunoRepository.findById(alunoCpf)
            .orElseThrow(() -> new IllegalArgumentException("Aluno inválido: " + alunoCpf));

        // Verificação: o aluno já tem uma classe com a mesma disciplina?
        boolean jaInscritoMesmaDisciplina = aluno.getClasses().stream()
            .anyMatch(c -> c.getDisciplina().equalsIgnoreCase(classe.getDisciplina()));

        if (jaInscritoMesmaDisciplina) {
            // Se já estiver inscrito em uma classe dessa disciplina, não adiciona
            System.out.println("Aluno já matriculado em disciplina " + classe.getDisciplina());
            return "redirect:/escola/index?erro=disciplina_duplicada";
        }

        // Caso contrário, adiciona normalmente
        classe.adicionarAluno(aluno);
        classeRepository.save(classe);
        return "redirect:/escola/index";
    }


    // Remover aluno de classe (usa request params)
    @PostMapping("/classes/remove-aluno")
    public String removeAlunoFromClasse(@RequestParam("class_cpf") Long classId,
                                        @RequestParam("aluno_cpf") String alunoCpf) {

        Classe classe = classeRepository.findById(classId)
            .orElseThrow(() -> new IllegalArgumentException("Classe inválida: " + classId));
        Aluno aluno = alunoRepository.findById(alunoCpf)
            .orElseThrow(() -> new IllegalArgumentException("Aluno inválido: " + alunoCpf));

        classe.removerAluno(aluno);
        classeRepository.save(classe);
        return "redirect:/escola/index";
    }

    // =======================
    // RELACIONAR PROFESSOR E CLASSE
    // =======================
    @PostMapping("/classes/assign-professor")
    public String assignProfessorToClasse(@RequestParam("class_id") Long classId,
                                        @RequestParam("professor_cpf") String professorCpf) {
        Classe classe = classeRepository.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException("Classe inválida: " + classId));
        Funcionario funcionario = funcionarioRepository.findById(professorCpf)
                .orElseThrow(() -> new IllegalArgumentException("Professor inválido: " + professorCpf));

        if (funcionario instanceof Professor) {
            classe.setFuncionario((Professor) funcionario);
            classeRepository.save(classe);
        }

        return "redirect:/escola/index";
    }

}
