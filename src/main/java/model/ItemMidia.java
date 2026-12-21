package model;


/**
 * Representa um livro, filme ou série do catálogo.
 */
public class ItemMidia {

    private int id;
    private String titulo;
    private String autorDiretor;
    private Integer anoLancamento;
    private String genero;
    private String sinopse;
    private String tipoMidia;
	public int getId() {
		return id;
	}
	
	public ItemMidia() {
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getAutorDiretor() {
		return autorDiretor;
	}
	public void setAutorDiretor(String autorDiretor) {
		this.autorDiretor = autorDiretor;
	}
	public Integer getAnoLancamento() {
		return anoLancamento;
	}
	public void setAnoLancamento(Integer anoLancamento) {
		this.anoLancamento = anoLancamento;
	}
	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	public String getSinopse() {
		return sinopse;
	}
	public void setSinopse(String sinopse) {
		this.sinopse = sinopse;
	}
	public String getTipoMidia() {
		return tipoMidia;
	}
	public void setTipoMidia(String tipoMidia) {
		this.tipoMidia = tipoMidia;
	}

	public ItemMidia(String titulo, String autorDiretor, Integer anoLancamento, String genero, String sinopse,
			String tipoMidia) {
		super();
		this.titulo = titulo;
		this.autorDiretor = autorDiretor;
		this.anoLancamento = anoLancamento;
		this.genero = genero;
		this.sinopse = sinopse;
		this.tipoMidia = tipoMidia;
	}

}