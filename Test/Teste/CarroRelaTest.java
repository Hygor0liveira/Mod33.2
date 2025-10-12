package Teste;

import org.junit.Test;
import Dao.*;
import domínio.*;

import java.math.BigDecimal;

import static org.junit.Assert.assertNotNull;

public class CarroRelaTest {

    private IMarcaDao marcaDao;
    private ICarroDao carroDao;
    private IAcessorioDao acessorioDao;
    private IDonoDao donoDao;

    public CarroRelaTest() {
        marcaDao = new MarcaDao();
        carroDao = new CarroDao();
        acessorioDao = new AcessorioDao();
        donoDao = new DonoDao();
    }

    @Test
    public void cadastrarTest() {
        Marca marca = criarMarca("AUDI");
        Dono dono = criarDono("Andre");
        Carro carro = criarCarro("A3");


        carro.setMarca(marca);
        carro.setDono(dono);
        dono.setCarro(carro);

        marcaDao.cadastrar(marca);
        donoDao.cadastrar(dono);

        for (Acessorio acc : carro.getAcessorios()) {
            acessorioDao.cadastrar(acc);
        }

        carroDao.cadastrar(carro);


        assertNotNull(marca.getId());
        assertNotNull(dono.getId());
        assertNotNull(carro.getId());
        for (Acessorio acc : carro.getAcessorios()) {
            assertNotNull(acc.getId());
        }
    }

    private Dono criarDono(String nome) {
        Dono dono = new Dono();
        dono.setCodigo("D" + System.currentTimeMillis());
        dono.setNome(nome);
        dono.setPais("Brasil");
        dono.setTelefone(99999999L);
        return dono;
    }

    private Acessorio criarAcessorio(String codigo, String item) {
        Acessorio acessorio = new Acessorio();
        acessorio.setCodigo(codigo + System.currentTimeMillis());
        acessorio.setNome(item);
        acessorio.setDescricao("Teto de vidro");
        acessorio.setValor(BigDecimal.valueOf(4000));
        return acessorio;
    }

    private Carro criarCarro(String modelo) {
        Carro carro = new Carro();
        carro.setCodigo("C" + System.currentTimeMillis());
        carro.setNome(modelo);
        carro.setValor(BigDecimal.valueOf(300000));
        carro.setAno(2023);

        Acessorio acessorio1 = criarAcessorio("T1", "Teto Solar");
        Acessorio acessorio2 = criarAcessorio("T2", "Película Solar");
        carro.addAcc(acessorio1);
        carro.addAcc(acessorio2);

        return carro;
    }

    private Marca criarMarca(String nome) {
        Marca marca = new Marca();
        marca.setCodigo("M" + System.currentTimeMillis());
        marca.setNome(nome);
        marca.setPais("Alemanha");
        return marca;
    }
}
