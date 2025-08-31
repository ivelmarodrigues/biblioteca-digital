package br.com.unifecaf.bibliotecadigital.controller;

import br.com.unifecaf.bibliotecadigital.model.Livro;
import br.com.unifecaf.bibliotecadigital.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/livros" )
@CrossOrigin(origins = "*") // Permite que qualquer front-end acesse esta API
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    // Endpoint para LISTAR TODOS os livros (GET)
    @GetMapping
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    // Endpoint para ADICIONAR um novo livro (POST)
    @PostMapping
    public ResponseEntity<Livro> adicionarLivro(@RequestBody Livro livro) {
        Livro novoLivro = livroRepository.save(livro);
        return new ResponseEntity<>(novoLivro, HttpStatus.CREATED);
    }

    // Endpoint para ATUALIZAR um livro existente (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizarLivro(@PathVariable Long id, @RequestBody Livro livroDetalhes) {
        Optional<Livro> livroOptional = livroRepository.findById(id);

        if (livroOptional.isPresent()) {
            Livro livroExistente = livroOptional.get();
            livroExistente.setTitulo(livroDetalhes.getTitulo());
            livroExistente.setAutor(livroDetalhes.getAutor());
            livroExistente.setAnoPublicacao(livroDetalhes.getAnoPublicacao());
            livroExistente.setEditora(livroDetalhes.getEditora());
            livroExistente.setStatus(livroDetalhes.getStatus());

            Livro livroAtualizado = livroRepository.save(livroExistente);
            return ResponseEntity.ok(livroAtualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Endpoint para DELETAR um livro (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivro(@PathVariable Long id) {
        if (livroRepository.existsById(id)) {
            livroRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
