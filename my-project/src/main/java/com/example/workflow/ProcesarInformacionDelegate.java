package com.example.workflow;

import com.example.workflow.model.AutenticacionLog;
import com.example.workflow.repository.AutenticacionLogRepository;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component("procesarInformacionDelegate")
@Slf4j
public class ProcesarInformacionDelegate implements JavaDelegate {

    @Autowired
    private AutenticacionLogRepository authRepository;

    @Override
    public void execute(DelegateExecution execution) {
        String usuario = (String) execution.getVariable("usuario");
        String password = (String) execution.getVariable("password");

        log.info("Procesando autenticación para usuario: {}", usuario);

        boolean credencialesValidas = usuario != null && password != null && password.length() >= 4;
        execution.setVariable("credencialesValidas", credencialesValidas);

        AutenticacionLog registro = new AutenticacionLog();
        registro.setUsuario(usuario);
        registro.setCredencialesValidas(credencialesValidas);
        registro.setFechaIntento(LocalDateTime.now());

        authRepository.save(registro);
        log.info("Resultado validación guardado en BD: {}", credencialesValidas);
    }
}