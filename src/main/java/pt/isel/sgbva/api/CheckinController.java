package pt.isel.sgbva.api;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import pt.isel.sgbva.dto.CartaoEmbarqueDTO;
import pt.isel.sgbva.dto.ConfirmarLugarRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinResponseDTO;
import pt.isel.sgbva.service.ICheckinService;

@RestController
public class CheckinController {

    private final ICheckinService checkinService;

    public CheckinController(ICheckinService checkinService) {
        this.checkinService = checkinService;
    }

    @PostMapping("/api/checkin/iniciar")
    public IniciarCheckinResponseDTO iniciar(@RequestBody IniciarCheckinRequestDTO pedido) {
        return checkinService.iniciarCheckin(pedido);
    }

    @PostMapping("/api/checkin/confirmar-lugar")
    public CartaoEmbarqueDTO confirmar(@RequestBody ConfirmarLugarRequestDTO pedido) {
        return checkinService.confirmarLugar(pedido);
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBusinessError(RuntimeException ex) {
        return ex.getMessage();
    }
}
