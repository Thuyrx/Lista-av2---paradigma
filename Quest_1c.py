import errno

def salvar(caminho, dados):
    """
    O algoritmo ele ira salvar os dados em um arquivo no caminho especificado. garantindo 
    o fechamento adequado do arquivo, mesmo em caso de erro. Tanto é IOError e Ex
    ception são tratados para garantir a robustez do código.
    """
    try:
        with open(caminho, "wb") as f:
            f.write(dados)
    except IOError as e:
        if hasattr(e, 'errno') and e.errno == errno.ENOENT:
            return -1  # erro de abertura
    except Exception as e:
        print(f"Erro inesperado ao salvar arquivo: {e}")
        raise
    else:
        return 0  # sucesso