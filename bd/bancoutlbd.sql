DROP DATABASE IF EXISTS bancoutl;
CREATE DATABASE bancoutl;
USE bancoutl;
CREATE TABLE cliente
(
	idCliente INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
	nombre VARCHAR(50) NOT NULL,
	apellidop VARCHAR(50) NOT NULL,
	apellidom VARCHAR(50),
	email VARCHAR(30),
	telefono VARCHAR(20)
)ENGINE=INNODB;

CREATE TABLE cuenta
(
	idCuenta INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
	numCuenta VARCHAR(30) NOT NULL UNIQUE,
	fechaCreacion DATE,
	sucursal VARCHAR(5),
	idCliente INT,
	FOREIGN KEY (idCliente) REFERENCES cliente(idCliente)
)ENGINE=INNODB;

CREATE TABLE deposito
(
	idDeposito INT(32) NOT NULL AUTO_INCREMENT PRIMARY KEY,
	idCuenta INT NOT NULL,
	fechaMovimiento DATE NOT NULL,
	horaMovimiento TIME NOT NULL,
	monto DOUBLE NOT NULL,
	FOREIGN KEY (idCuenta) REFERENCES cuenta(idCuenta)
);

CREATE TABLE retiro
(
	idRetiro INT(32) NOT NULL AUTO_INCREMENT PRIMARY KEY,
	idCuenta INT NOT NULL,
	fechaMovimiento DATE NOT NULL,
	horaMovimiento TIME NOT NULL,
	monto DOUBLE NOT NULL,
	FOREIGN KEY (idCuenta) REFERENCES cuenta(idCuenta)
);

CREATE VIEW vista_saldo AS
(
	SELECT CONCAT(cl.nombre, ' ', cl.apellidop, ' ', cl.apellidom) AS Cliente, c.numCuenta AS No_Cuenta, 
	  SUM(dep.monto) AS Saldo_Favor, SUM(ret.monto) AS Saldo_Contra
	FROM cliente cl INNER JOIN cuenta c ON cl.idCliente = c.idCliente 
		LEFT OUTER JOIN deposito dep ON c.idCuenta = dep.idCuenta
		LEFT OUTER JOIN retiro ret ON c.idCuenta = ret.idCuenta
	GROUP BY cl.idCliente, c.idCuenta
	ORDER BY Cliente
);