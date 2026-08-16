USE bancoutl;


INSERT INTO cliente(nombre, apellidop, apellidom, email, telefono)
VALUES('MONICA HENRRIETTE', 'FLORES', 'SIERRA', 'mhenrriette@hotmail.com', '01-477-716-56-37');

INSERT INTO cliente(nombre, apellidop, apellidom, email, telefono)
VALUES('JOSE MAURICIO', 'LARA', 'HINOJOSA', 'jmlara@hotmail.com', '01-477-323-55-78');

INSERT INTO cliente(nombre, apellidop, apellidom, email, telefono)
VALUES('LUIS FERNANDO', 'LEON', 'RAMIREZ', ' lleon@gmail.com', '01-477-278-29-11');

INSERT INTO cliente(nombre, apellidop, apellidom, email, telefono)
VALUES('VIRIDIANA', 'PADILLA', 'LIRA', 'superviry@hotmail.com', '01-477-711-16-63');

INSERT INTO cliente(nombre, apellidop, apellidom, email, telefono)
VALUES('DANNY', 'HERNANDEZ', 'ALDABA', 'daldaba@gmail.com', '01-477-716-33-44');



INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('14539988756412354986', STR_TO_DATE('04-01-2024', '%d-%m-%Y'), '1680', 1);

INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('45983264985612473987', STR_TO_DATE('16-01-2024', '%d-%m-%Y'), '2250', 2);

INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('16549875365498745566', STR_TO_DATE('01-01-2024', '%d-%m-%Y'), '2302', 3);

INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('35644499556833651459', STR_TO_DATE('02-01-2024', '%d-%m-%Y'), '3103', 4);

INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('45683366459878956541', STR_TO_DATE('03-01-2024', '%d-%m-%Y'), '1672', 5);

INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('32156897456899983364', STR_TO_DATE('06-01-2024', '%d-%m-%Y'), '1680', 4);

INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('45981111555836975429', STR_TO_DATE('15-01-2024', '%d-%m-%Y'), '1425', 1);

INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente)
VALUES('16459875689595594149', STR_TO_DATE('30-01-2024', '%d-%m-%Y'), '2250', 1);



INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(1, STR_TO_DATE('01-02-2024', '%d-%m-%Y'), '09:15:12', 47650);

INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(2, STR_TO_DATE('03-02-2024', '%d-%m-%Y'), '10:00:00', 75980);

INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(3, STR_TO_DATE('03-02-2024', '%d-%m-%Y'), '10:05:21', 1500);

INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(4, STR_TO_DATE('04-02-2024', '%d-%m-%Y'), '14:21:45', 112000);

INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(5, STR_TO_DATE('05-02-2024', '%d-%m-%Y'), '11:45:56', 235640);

INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(6, STR_TO_DATE('05-02-2024', '%d-%m-%Y'), '12:01:10', 12700);

INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(7, STR_TO_DATE('05-02-2024', '%d-%m-%Y'), '12:01:11', 14000);

INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto)
VALUES(8, STR_TO_DATE('05-02-2024', '%d-%m-%Y'), '14:05:33', 1000);
