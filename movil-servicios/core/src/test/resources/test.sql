------------------------------------------------------------------------------------
-- Destacadas de PIT_NOTICIA_MOVIL
------------------------------------------------------------------------------------
select
    noticiamov0_.CODIGO_NOTICIA_MOVIL as col_0_0_,
    noticiamov0_.FECHA_CREACION as col_1_0_,
    noticiamov0_.TITULO as col_2_0_,
    noticiamov0_.CONTENIDO as col_3_0_,
    noticiamov0_.NOTICIA_PORTAL as col_4_0_,
    noticiamov0_.CONTENT_TYPE as col_5_0_,
    noticiamov0_.IMAGEN as col_6_0_,
    noticiapor1_.IMAGEN as col_7_0_
from
    PIT_NOTICIA_MOVIL noticiamov0_
inner join
    PIT_NOTICIA noticiapor1_
        on noticiamov0_.CODIGO_NOTICIA=noticiapor1_.CODIGO_NOTICIA
where
    noticiamov0_.ESTADO=?
    and noticiamov0_.ORDEN_MARQUESINA>0
order by
    noticiamov0_.ORDEN_MARQUESINA asc;

------------------------------------------------------------------------------------
-- Destacadas de PIT_NOTICIA
------------------------------------------------------------------------------------
select
    *
from
    ( select
        noticiapor0_.CODIGO_NOTICIA as CODIGO1_0_,
        noticiapor0_.DESCRIPCION as DESCRIPC2_0_,
        noticiapor0_.DESCRIPCION_GRANDE as DESCRIPC3_0_,
        noticiapor0_.ESTADO as ESTADO4_0_,
        noticiapor0_.FECHA_CREACION as FECHA5_0_,
        noticiapor0_.FECHA_FIN_PUBLICACION as FECHA6_0_,
        noticiapor0_.FECHA_INICIO_PUBLICACION as FECHA7_0_,
        noticiapor0_.IMAGEN as IMAGEN8_0_,
        noticiapor0_.IMPORTANCIA as IMPORTAN9_0_,
        noticiapor0_.ORDEN_MARQUESINA as ORDEN10_0_,
        noticiapor0_.TITULO as TITULO11_0_
    from
        PIT_NOTICIA noticiapor0_
    where
        noticiapor0_.ESTADO='ACT'
        and noticiapor0_.ORDEN_MARQUESINA>0
    order by
            noticiapor0_.FECHA_INICIO_PUBLICACION desc )
where
    rownum <= 4;

------------------------------------------------------------------------------------
-- Noticias de PIT_NOTICIA_MOVIL
------------------------------------------------------------------------------------
select
    *
from
    ( select
        noticiamov0_.CODIGO_NOTICIA_MOVIL as col_0_0_,
        noticiamov0_.FECHA_CREACION as col_1_0_,
        noticiamov0_.TITULO as col_2_0_
    from
        PIT_NOTICIA_MOVIL noticiamov0_
    inner join
        PIT_NOTICIA noticiapor1_
            on noticiamov0_.CODIGO_NOTICIA=noticiapor1_.CODIGO_NOTICIA
    where
        noticiamov0_.ESTADO='ACT'
        and noticiamov0_.ORDEN_MARQUESINA=0
    order by
        noticiapor1_.FECHA_INICIO_PUBLICACION desc )
where
    rownum <= 4;

------------------------------------------------------------------------------------
-- IDs de # primeras noticias de PIT_NOTICIA
-- Solamente usada en la nueva version del servicio
------------------------------------------------------------------------------------
select
    *
from
    ( select
        noticiapor0_.CODIGO_NOTICIA as col_0_0_
    from
        PIT_NOTICIA noticiapor0_
    where
        noticiapor0_.ESTADO='ACT'
        and noticiapor0_.ORDEN_MARQUESINA>0
    order by
        noticiapor0_.FECHA_INICIO_PUBLICACION desc )
where
    rownum <= 4;

------------------------------------------------------------------------------------
-- Noticias sin considerar las # primeras de PIT_NOTICIA
------------------------------------------------------------------------------------
select
    *
from
    ( select
        noticiapor0_.CODIGO_NOTICIA as col_0_0_,
        noticiapor0_.FECHA_INICIO_PUBLICACION as col_1_0_,
        noticiapor0_.TITULO as col_2_0_
    from
        PIT_NOTICIA noticiapor0_
    where
        noticiapor0_.ESTADO='ACT'
        and (
            noticiapor0_.CODIGO_NOTICIA not in  (
                170 , 168 , 6752 , 6851
            )
        )
    order by
        noticiapor0_.FECHA_INICIO_PUBLICACION desc )
where
    rownum <= 3;