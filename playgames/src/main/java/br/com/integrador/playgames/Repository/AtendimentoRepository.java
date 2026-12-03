package br.com.integrador.playgames.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.integrador.playgames.Model.Atendimento;

public interface AtendimentoRepository
        extends JpaRepository<Atendimento, Long> {

    // Listar atendimentos pelo ID do funcionário
    List<Atendimento> findAllByFuncionario_IdOrderByRecebimentoDesc(
            Long funcionarioId);

    // Buscar atendimento pelo ID do funcionário
    Optional<Atendimento> findByIdAndFuncionario_Id(
            Long id, Long funcionarioId);

    // Listar atendimentos pelo ID do usuário
    List<Atendimento> findAllByUsuario_IdOrderByRecebimentoDesc(
            Long usuarioId);

    // Buscar atendimento pelo ID do usuário
    Optional<Atendimento> findByIdAndUsuario_Id(
            Long id, Long usuarioId);

    // Listar atendimentos pelo e-mail do funcionário
    List<Atendimento> findAllByFuncionario_Usuario_EmailOrderByRecebimentoDesc(
            String email);

    // Buscar atendimento pelo e-mail do funcionário
    Optional<Atendimento> findByIdAndFuncionario_Usuario_Email(
            Long id, String email);

    // Listar atendimentos pelo e-mail do cliente
    List<Atendimento> findAllByUsuario_EmailOrderByRecebimentoDesc(
            String email);

    // Buscar atendimento pelo e-mail do cliente
    Optional<Atendimento> findByIdAndUsuario_Email(
            Long id, String email);
}