package abanobsaid.u5_w2_d3.services;

import abanobsaid.u5_w2_d3.entities.Author;
import abanobsaid.u5_w2_d3.entities.BlogPost;
import abanobsaid.u5_w2_d3.exceptions.BadRequestException;
import abanobsaid.u5_w2_d3.exceptions.NotFoundException;
import abanobsaid.u5_w2_d3.payloads.NewBlogPostPayload;
import abanobsaid.u5_w2_d3.repositories.AuthorsRepository;
import abanobsaid.u5_w2_d3.repositories.BlogPostsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BlogPostsService {

    @Autowired
    private BlogPostsRepository blogPostsRepository;

    @Autowired
    private AuthorsRepository authorsRepository;

    public Page<BlogPost> findAll(int page, int size, String sortBy) {
        return this.blogPostsRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    public BlogPost findById(UUID blogPostId) {
        return this.blogPostsRepository.findById(blogPostId)
                .orElseThrow(() -> new NotFoundException("BlogPost con id " + blogPostId + " non trovato!"));
    }

    public BlogPost save(NewBlogPostPayload body) {
        checkBlogPostPayload(body);

        Author author = this.authorsRepository.findById(body.getAuthorId())
                .orElseThrow(() -> new NotFoundException("Autore con id " + body.getAuthorId() + " non trovato!"));

        String coverUrl = "https://picsum.photos/seed/" + UUID.randomUUID() + "/600/400";

        BlogPost newBlogPost = new BlogPost(
                body.getCategoria(),
                body.getTitolo(),
                coverUrl,
                body.getContenuto(),
                body.getTempoDiLettura(),
                author
        );

        return this.blogPostsRepository.save(newBlogPost);
    }

    public BlogPost findByIdAndUpdate(UUID blogPostId, NewBlogPostPayload body) {
        checkBlogPostPayload(body);

        BlogPost found = this.findById(blogPostId);

        Author author = this.authorsRepository.findById(body.getAuthorId())
                .orElseThrow(() -> new NotFoundException("Autore con id " + body.getAuthorId() + " non trovato!"));

        found.setCategoria(body.getCategoria());
        found.setTitolo(body.getTitolo());
        found.setContenuto(body.getContenuto());
        found.setTempoDiLettura(body.getTempoDiLettura());
        found.setAuthor(author);

        return this.blogPostsRepository.save(found);
    }

    public void findByIdAndDelete(UUID blogPostId) {
        BlogPost found = this.findById(blogPostId);
        this.blogPostsRepository.delete(found);
    }

    private void checkBlogPostPayload(NewBlogPostPayload body) {
        if (body.getCategoria() == null || body.getCategoria().isBlank()) {
            throw new BadRequestException("La categoria è obbligatoria!");
        }

        if (body.getTitolo() == null || body.getTitolo().isBlank()) {
            throw new BadRequestException("Il titolo è obbligatorio!");
        }

        if (body.getContenuto() == null || body.getContenuto().isBlank()) {
            throw new BadRequestException("Il contenuto è obbligatorio!");
        }

        if (body.getTempoDiLettura() <= 0) {
            throw new BadRequestException("Il tempo di lettura deve essere maggiore di 0!");
        }

        if (body.getAuthorId() == null) {
            throw new BadRequestException("L'authorId è obbligatorio!");
        }
    }
}