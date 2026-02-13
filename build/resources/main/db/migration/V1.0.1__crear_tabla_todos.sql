CREATE TABLE public.todos
(
    id      SERIAL,
    user_id INTEGER NOT NULL,
    title    VARCHAR(128),
    completed boolean,
    CONSTRAINT todo_pkey PRIMARY KEY (id)
);

insert into todos(user_id,title,completed) values( 1, 'delectus aut autem', false);
insert into todos(user_id,title,completed) values( 1, 'quis ut nam facilis et officia qui', false);
insert into todos(user_id,title,completed) values( 1, 'fugiat veniam minus', false);
insert into todos(user_id,title,completed) values( 2, 'et porro tempora', false);
