class FileError : public std::exception {
private:
    std::string message;
public:
    FileError(const std::string& msg) : message(msg) {}
    const char* what() const noexcept override {
        return message.c_str();
    }
};

void salvar(const std::string& caminho, const std::vector<uint8_t>& dados) {
    FILE* f = nullptr;
    try {
        f = fopen(caminho.c_str(), "wb");
        if (!f) {
            throw FileError("Erro ao abrir arquivo: " + caminho);
        }
        
        if (fwrite(dados.data(), 1, dados.size(), f) != dados.size()) {
            throw FileError("Erro ao gravar dados no arquivo");
        }
        
        if (fclose(f) != 0) {
            f = nullptr;
            throw FileError("Erro ao fechar arquivo");
        }
        f = nullptr;
    } catch (const FileError& e) {
        if (f) fclose(f);
        throw;
    }
}