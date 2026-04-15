package abanobsaid.u5_w2_d3.services;

import abanobsaid.u5_w2_d3.entities.Author;
import abanobsaid.u5_w2_d3.exceptions.BadRequestException;
import abanobsaid.u5_w2_d3.exceptions.NotFoundException;
import abanobsaid.u5_w2_d3.payloads.NewAuthorPayload;
import abanobsaid.u5_w2_d3.repositories.AuthorsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AuthorsService {

    @Autowired
    private AuthorsRepository authorsRepository;

    public List<Author> findAll() {
        return this.authorsRepository.findAll();
    }

    public Author findById(UUID authorId) {
        return this.authorsRepository.findById(authorId)
                .orElseThrow(() -> new NotFoundException("Autore con id " + authorId + " non trovato!"));
    }

    public Author save(NewAuthorPayload body) {
        checkAuthorPayload(body);

        String avatarUrl = "https://ui-avatars.com/api/?name="
                + body.getNome() + "+" + body.getCognome();

        Author newAuthor = new Author(
                body.getNome(),
                body.getCognome(),
                body.getEmail(),
                body.getDataDiNascita(),
                avatarUrl
        );

        return this.authorsRepository.save(newAuthor);
    }

    public Author findByIdAndUpdate(UUID authorId, NewAuthorPayload body) {
        checkAuthorPayload(body);

        Author found = this.findById(authorId);

        found.setNome(body.getNome());
        found.setCognome(body.getCognome());
        found.setEmail(body.getEmail());
        found.setDataDiNascita(body.getDataDiNascita());

        String avatarUrl = "https://ui-avatars.com/api/?name="
                + body.getNome() + "+" + body.getCognome();

        found.setAvatar(avatarUrl);

        return this.authorsRepository.save(found);
    }

    public void findByIdAndDelete(UUID authorId) {
        Author found = this.findById(authorId);
        this.authorsRepository.delete(found);
    }

    private void checkAuthorPayload(NewAuthorPayload body) {
        if (body.getNome() == null || body.getNome().isBlank()) {
            throw new BadRequestException("Il nome è obbligatorio!");
        }

        if (body.getCognome() == null || body.getCognome().isBlank()) {
            throw new BadRequestException("Il cognome è obbligatorio!");
        }

        if (body.getEmail() == null || body.getEmail().isBlank()) {
            throw new BadRequestException("L'email è obbligatoria!");
        }

        if (body.getDataDiNascita() == null || body.getDataDiNascita().isBlank()) {
            throw new BadRequestException("La data di nascita è obbligatoria!");
        }
    }
}