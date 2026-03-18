SELECT c.nombre
FROM cliente c
JOIN inscripcion i
    ON c.id = i.idCliente
JOIN disponibilidad d
    ON d.idProducto = i.idProducto
LEFT JOIN visitan v
    ON v.idCliente = c.id
    AND v.idSucursal = d.idSucursal
GROUP BY c.id, c.nombre, i.idProducto
HAVING COUNT(d.idSucursal) = COUNT(v.idSucursal);