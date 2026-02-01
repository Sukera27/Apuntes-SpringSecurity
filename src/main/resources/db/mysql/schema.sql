-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema socialnetwork
-- -----------------------------------------------------
DROP SCHEMA IF EXISTS `socialnetwork` ;

-- -----------------------------------------------------
-- Schema socialnetwork
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `socialnetwork` DEFAULT CHARACTER SET utf8 ;
SHOW WARNINGS;
USE `socialnetwork` ;

-- -----------------------------------------------------
-- Table `socialnetwork`.`roles`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `socialnetwork`.`roles` ;

SHOW WARNINGS;
CREATE TABLE IF NOT EXISTS `socialnetwork`.`roles` (
  `rol_id` INT NOT NULL AUTO_INCREMENT,
  `rol_name` VARCHAR(5) NOT NULL,
  PRIMARY KEY (`rol_id`))
ENGINE = InnoDB;

SHOW WARNINGS;
CREATE UNIQUE INDEX `rol_name_UNIQUE` ON `socialnetwork`.`roles` (`rol_name` ASC) VISIBLE;

SHOW WARNINGS;

-- -----------------------------------------------------
-- Table `socialnetwork`.`users`
-- -----------------------------------------------------
DROP TABLE IF EXISTS `socialnetwork`.`users` ;

SHOW WARNINGS;
CREATE TABLE IF NOT EXISTS `socialnetwork`.`users` (
  `user_id` INT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(20) NOT NULL,
  `email` VARCHAR(90) NOT NULL,
  `password` CHAR(60) NOT NULL,
  `description` LONGTEXT NULL,
  `create_date` DATE NOT NULL,
  `roles_rol_id` INT NOT NULL,
  PRIMARY KEY (`user_id`, `roles_rol_id`),
  CONSTRAINT `fk_users_roles`
    FOREIGN KEY (`roles_rol_id`)
    REFERENCES `socialnetwork`.`roles` (`rol_id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

SHOW WARNINGS;
CREATE UNIQUE INDEX `username_UNIQUE` ON `socialnetwork`.`users` (`username` ASC) VISIBLE;

SHOW WARNINGS;
CREATE UNIQUE INDEX `email_UNIQUE` ON `socialnetwork`.`users` (`email` ASC) VISIBLE;

SHOW WARNINGS;
CREATE INDEX `fk_users_roles_idx` ON `socialnetwork`.`users` (`roles_rol_id` ASC) VISIBLE;

SHOW WARNINGS;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
