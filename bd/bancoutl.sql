#ESTA TRANSACCIÓN NO SERA EJECUTADA
#YA QUE AL FINAL LA CANCELAMOS Y DESHACEMOS LOS CAMBIOS CON 'ROLLBACK':
USE bancoutl;
BEGIN;
INSERT INTO retiro (idCuenta, fechaMovimiento, horaMovimiento, monto) 
VALUES(2, STR_TO_DATE('11-03-2024', '%d-%m-%Y'), '07:00:00', 50000);
ROLLBACK;


#ESTA TRANSACCIÓN SI SERA EJECUTADA
USE bancoutl;
BEGIN;
INSERT INTO retiro (idCuenta, fechaMovimiento, horaMovimiento, monto) 
VALUES(2, STR_TO_DATE('11-03-2024', '%d-%m-%Y'), '07:00:00', 50000);
COMMIT;

CREATE VIEW vista_depositos AS
	SELECT c.idCuenta, SUM(monto) AS Saldo_Favor 
	FROM deposito d INNER JOIN cuenta c ON d.idCuenta = c.idCuenta GROUP BY c.idCuenta;
CREATE VIEW vista_retiros AS
	SELECT c.idCuenta, SUM(monto) AS Saldo_Contra 
	FROM retiro r INNER JOIN cuenta c ON r.idCuenta = c.idCuenta GROUP BY c.idCuenta;
CREATE VIEW vista_clientes AS
	SELECT cl.nombre, cl.apellidop, cl.apellidom, c.numCuenta, c.idCuenta 
	FROM cliente cl INNER JOIN cuenta c ON cl.idCliente = c.idCliente;
CREATE VIEW vista_saldos AS
	SELECT CONCAT(vc.nombre, ' ', vc.apellidop, ' ', vc.apellidom) AS Cliente, vc.numCuenta AS No_Cuenta, 
	       IF(vd.Saldo_Favor IS NULL, 0, vd.Saldo_Favor) AS Saldo_Favor, IF(vr.Saldo_Contra IS NULL, 0, vr.Saldo_Contra) AS Saldo_Contra
	FROM vista_clientes vc 
		LEFT JOIN vista_depositos vd ON vd.idCuenta = vc.idCuenta 
		LEFT JOIN vista_retiros vr ON vr.idCuenta = vc.idcuenta;


select * from vista_saldos;

select * from retiro;
