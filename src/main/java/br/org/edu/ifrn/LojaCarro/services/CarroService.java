package br.org.edu.ifrn.LojaCarro.services;

import br.org.edu.ifrn.LojaCarro.model.Carro;
import br.org.edu.ifrn.LojaCarro.model.SituacaoVeiculo;
import br.org.edu.ifrn.LojaCarro.repository.CarroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class CarroService {

    @Autowired
    private CarroRepository carroRepository;

    @Autowired
    private LogService logService;

    private final String PASTA_IMAGENS = "IMG/";
    private static final List<String> TIPOS_PERMITIDOS = List.of(
            "image/jpeg", "image/jpg", "image/png", "image/webp"
    );

    public List<Carro> listarTodos() {
        return carroRepository.findAll();
    }

    public Carro buscarPorId(Long id) {
        return carroRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado."));
    }

    public Carro salvar(Carro carro, MultipartFile imagem) throws IOException {
        if (imagem == null || imagem.isEmpty()) {
            throw new IllegalArgumentException("A fotografia principal do veículo é obrigatória.");
        }
        String nomeArquivo = salvarImagem(imagem);
        carro.setCaminhoImagem(nomeArquivo);
        if (carro.getSituacao() == null) {
            carro.setSituacao(SituacaoVeiculo.DISPONIVEL);
        }

        Carro salvo = carroRepository.save(carro);
        logService.registrarEEnviarLog(salvo.getId(), "Novo veículo cadastrado na loja");
        return salvo;
    }

    public Carro atualizar(Long id, Carro dados, MultipartFile imagem) throws IOException {
        Carro existente = buscarPorId(id);

        existente.setMarca(dados.getMarca());
        existente.setModelo(dados.getModelo());
        existente.setAnoFabricacao(dados.getAnoFabricacao());
        existente.setAnoModelo(dados.getAnoModelo());
        existente.setCor(dados.getCor());
        existente.setQuilometragem(dados.getQuilometragem());
        existente.setTipoCombustivel(dados.getTipoCombustivel());
        existente.setTipoTransmissao(dados.getTipoTransmissao());
        existente.setPreco(dados.getPreco());
        existente.setDescricao(dados.getDescricao());
        if (dados.getSituacao() != null) {
            existente.setSituacao(dados.getSituacao());
        }
        if (imagem != null && !imagem.isEmpty()) {
            existente.setCaminhoImagem(salvarImagem(imagem));
        }

        Carro atualizado = carroRepository.save(existente);
        logService.registrarEEnviarLog(atualizado.getId(), "Veículo atualizado");
        return atualizado;
    }

    public Carro alterarSituacao(Long id, SituacaoVeiculo novaSituacao) {
        Carro carro = buscarPorId(id);
        carro.setSituacao(novaSituacao);
        Carro atualizado = carroRepository.save(carro);
        logService.registrarEEnviarLog(atualizado.getId(), "Situação alterada para " + novaSituacao);
        return atualizado;
    }

    private String salvarImagem(MultipartFile imagem) throws IOException {
        if (imagem.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException("A imagem excede o limite de 5MB.");
        }
        String contentType = imagem.getContentType();
        if (contentType == null || !TIPOS_PERMITIDOS.contains(contentType.toLowerCase())) {
            throw new IllegalArgumentException("Formato inválido. Use JPG, JPEG, PNG ou WebP.");
        }

        Path diretorio = Paths.get(PASTA_IMAGENS);
        if (!Files.exists(diretorio)) {
            Files.createDirectories(diretorio);
        }

        String nomeArquivo = UUID.randomUUID() + "_" + imagem.getOriginalFilename();
        Files.copy(imagem.getInputStream(), diretorio.resolve(nomeArquivo));
        return nomeArquivo;
    }
}