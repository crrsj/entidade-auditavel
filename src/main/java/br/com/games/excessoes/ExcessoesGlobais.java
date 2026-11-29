package br.com.games.excessoes;


import br.com.games.dto.AtributosValidos;
import br.com.games.dto.MensagemDeErro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExcessoesGlobais {

    @ExceptionHandler(GameNaoEncontrado.class)
    public ResponseEntity<MensagemDeErro>gameNaoEncontrado(GameNaoEncontrado game){
     var mensagem = new MensagemDeErro(HttpStatus.NOT_FOUND, game.getMessage());
     return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mensagem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?>validandoAtributos(MethodArgumentNotValidException exception){
        var erros = exception.getFieldErrors();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros.stream().map(AtributosValidos::new).toList());
    }
}
