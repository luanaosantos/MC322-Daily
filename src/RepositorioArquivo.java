import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class RepositorioArquivo {
    private final Path arquivo;
    public RepositorioArquivo(Path arquivo) {
        if (arquivo == null) throw new IllegalArgumentException("Caminho do arquivo não pode ser nulo.");
        this.arquivo = arquivo;
    }
    public void salvar(DadosDaily dados) throws IOException {
        if (dados == null) throw new IllegalArgumentException("Dados não podem ser nulos.");
        Path pasta = arquivo.toAbsolutePath().getParent();
        if (pasta != null) Files.createDirectories(pasta);
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(arquivo))) { out.writeObject(dados); }
    }
    public DadosDaily carregar() throws IOException {
        if (!Files.exists(arquivo)) return null;
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(arquivo))) {
            Object objeto = in.readObject();
            if (!(objeto instanceof DadosDaily)) throw new IOException("Arquivo não contém dados válidos do DAILY.");
            return (DadosDaily) objeto;
        } catch (ClassNotFoundException e) { throw new IOException("Não foi possível reconhecer os dados salvos.", e); }
    }
}
