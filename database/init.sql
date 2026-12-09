create table if not exists produto(

    is serial primary key,
    nome varchar(120) not null,
    descricao varchar(255) not null,
    preco numeric(10,2) not null check(preco >= 0),
    ativo boolean not null default true);

  ---------------------------------------------------------------

create table if not exists usuario(
    id serial primary key,
    nome varchar(120) not null,
    email varchar(150) not null unique,
    senha varchar(255) not null,
    ativo boolean not null default true);

--------------------------------------------------------------------

create table if not exists pedido(

  id serial primary key,
  usuario_id integer not null,
  data_hora timestamp not null default current_timestamp,
  total numeric(10,2) not null check(total >= 0),

  constraint fk_pedido_user foreign key (usuario_id) references usuario(id));

---------------------------------------------------------------------------
create table if not exists pedido_item(

    id serial primary key,
    pedido_id integer not null,
    produto_id integer not null,
    quantidade integer not null check (quantidade >0),
    preco_unitario numeric(10,2) not null check (preco_unitario >=0),

    constraint fk_item_pedido foreign key (pedido_id) references pedido(id),
    constraint fk_item_produto foreign key (produto_id) references produto(id)
    );
----------------------------------------------------------------------

insert into produto (nome, descricao, preco)
values
    ('Notebook', 'Eletrônico', 3500.00),
    ('Mouse', 'Eletrônico', 80.00),
    ('Teclado Mecânico', 'Eletrônico', 250.00),
    ('Monitor', 'Eletrônico', 1200.00),
    ('Headset', 'Eletrônico', 180.00);

--------------------------------------------------------------------

insert into usuario(nome, email, senha, ativo)
values
 ('admin', 'admin@60.com', 'admin123', true);
  