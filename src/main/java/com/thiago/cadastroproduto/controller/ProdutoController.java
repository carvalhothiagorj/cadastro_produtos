package com.thiago.cadastroproduto.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thiago.cadastroproduto.model.Produto;
import com.thiago.cadastroproduto.repository.ProdutoRepository;

@Controller
public class ProdutoController {

	@Autowired
	private ProdutoRepository produtoRepository;

	// Formulário para novo produto
	@GetMapping("/")
	public String formNovoProduto(Model model) {
		model.addAttribute("produto", new Produto());
		return "form.html";
	}

	// Atualizar
	@PostMapping("/produtos")
	public String salvar(Produto produto) {
		produtoRepository.save(produto);
		return "redirect:/lista";
	}

	// Listar
	@GetMapping("/lista")
	public String listar(Model model) {
		List<Produto> produtos = produtoRepository.findAll();
		model.addAttribute("produtos", produtos);
		return "lista.html";
	}

	// Buscar por nome
	@GetMapping("/buscar")
	public String buscarPorNome(@RequestParam("nome") String nome, Model model) {
		List<Produto> resultados = produtoRepository.findByNomeContainingIgnoreCase(nome);
		model.addAttribute("produtos", resultados);
		return "lista.html";
	}

	// Editar
	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		Produto produto = produtoRepository.findById(id).orElse(null);
		model.addAttribute("produto", produto);
		return "form-editar.html";
	}

	// Excluir
	@PostMapping("/excluir/{id}")
	public String excluir(@PathVariable Long id) {
		produtoRepository.deleteById(id);
		return "redirect:/lista";
	}
}
