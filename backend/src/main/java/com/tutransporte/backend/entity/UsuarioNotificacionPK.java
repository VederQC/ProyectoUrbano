package com.tutransporte.backend.entity;

import java.io.Serializable;
import java.util.Objects;

public class UsuarioNotificacionPK implements Serializable {
    private Integer notificacion;
    private Integer usuario;

    public UsuarioNotificacionPK() {}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UsuarioNotificacionPK that)) return false;
        return Objects.equals(notificacion, that.notificacion) && Objects.equals(usuario, that.usuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(notificacion, usuario);
    }
}
