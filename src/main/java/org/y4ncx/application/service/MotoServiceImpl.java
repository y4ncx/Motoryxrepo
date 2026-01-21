package org.y4ncx.application.service;

import org.y4ncx.domain.model.Moto;
import org.y4ncx.domain.ports.in.MotoService;
import org.y4ncx.domain.ports.out.MotoRepository;

import java.util.List;

public class MotoServiceImpl implements MotoService {

    private final MotoRepository motoRepository;

    // INSTANCIANDO ATRIBUTO MOTOREPOIMPL

    public MotoServiceImpl(MotoRepository motoRepository){
        this.motoRepository = motoRepository;
    }

    // CREACION DE METODOS

    @Override
    public Moto crearMoto(Moto moto) {
        // PIENSA
        if (moto == null) {
            throw new RuntimeException("La moto no puede ser nula");
        }

        // EJECUTA

        return motoRepository.save(moto);
    }

    @Override
    public Moto editarMoto(Long id, Moto motoEditada){
        //PIENSA
        Moto motoExistente = motoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Moto no encontrada"));

        motoExistente.setMarca(motoEditada.getMarca());
        motoExistente.setModelo(motoEditada.getModelo());
        motoExistente.setCilindraje(motoEditada.getCilindraje());

        // EJECUTA
        return motoRepository.save(motoExistente);
    }

    @Override
    public void eliminarMoto(Long id) {
        //PIENSA
        Moto moto = motoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Moto no encontrada"));

        //EJECUTA
        motoRepository.deleteById(moto.getId());
    }

    @Override
    public List<Moto> listarMotos() {
        // NO PIENSA, SOLO ORQUESTA

        return motoRepository.findAll();
    }

    @Override
    public Moto obtenerMotoPorId(Long id) {
        // PIENSA
        return motoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Moto no encontrada"));
    }

}
