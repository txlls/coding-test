DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  dept_id VARCHAR(50),
  user_name VARCHAR(30) NOT NULL,
  nick_name VARCHAR(30) NOT NULL,
  user_type VARCHAR(2),
  email VARCHAR(50),
  phone_number VARCHAR(11),
  sex VARCHAR(20),
  avatar VARCHAR(200),
  password VARCHAR(100),
  status VARCHAR(1),
  del_flag VARCHAR(1),
  login_ip VARCHAR(128),
  login_date TIMESTAMP,
  create_by VARCHAR(64),
  create_time TIMESTAMP,
  update_by VARCHAR(64),
  update_time TIMESTAMP,
  remark VARCHAR(500),
  pwd_update_date TIMESTAMP
);

ALTER TABLE sys_user ALTER COLUMN user_id RESTART WITH 200;

CREATE UNIQUE INDEX IF NOT EXISTS idx_u ON sys_user(user_name);