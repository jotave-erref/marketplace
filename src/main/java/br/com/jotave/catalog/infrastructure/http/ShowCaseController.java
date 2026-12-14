package br.com.jotave.catalog.infrastructure.http;

import br.com.jotave.catalog.application.ShowCaseUseCase;
import br.com.jotave.catalog.application.dto.EventOutput;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/showcase")
public class ShowCaseController {

    private final ShowCaseUseCase showCase;

    public ShowCaseController(ShowCaseUseCase showCase) {
        this.showCase = showCase;
    }

    @GetMapping
    public List<EventOutput> getShowCases(){
        return showCase.execute();
    }
}
