-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema filmate
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema filmate
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `filmate` DEFAULT CHARACTER SET utf8;
USE `filmate` ;

-- -----------------------------------------------------
-- Table `filmate`.`krajina_povodu`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`krajina_povodu` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `krajina` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`žáner`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`žáner` (
  `id` BIGINT NOT NULL auto_increment,
  `názov` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`film`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`film` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `nazov` VARCHAR(45) NOT NULL,
  `rok_vydania` YEAR NOT NULL,
  `dlzka_filmu` TIME NOT NULL,
  `žáner_id` BIGINT NOT NULL,
  `krajina_povodu_id` BIGINT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_film_krajina_povodu1_idx` (`krajina_povodu_id` ASC) VISIBLE,
  INDEX `fk_film_žáner1_idx` (`žáner_id` ASC) VISIBLE,
  CONSTRAINT `fk_film_krajina_povodu1`
    FOREIGN KEY (`krajina_povodu_id`)
    REFERENCES `filmate`.`krajina_povodu` (`id`)
    ON DELETE NO ACTION
    ON UPDATE cascade,
  CONSTRAINT `fk_film_žáner1`
    FOREIGN KEY (`žáner_id`)
    REFERENCES `filmate`.`žáner` (`id`)
    ON DELETE NO ACTION
    ON UPDATE cascade)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`zoznam_filmov`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`zoznam_filmov` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `nazov` VARCHAR(45) NOT NULL,
  `popis` TEXT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`pouzivatel`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`pouzivatel` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(45) NOT NULL,
  `heslo`  VARCHAR(60) NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `username_UNIQUE` (`username` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`videny_film`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`videny_film` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `pouzivatel_id` BIGINT NOT NULL,
  `film_id` BIGINT NOT NULL,
  `cas_pozretia` DATETIME NOT NULL,
  `hodnotenie` INT ZEROFILL UNSIGNED NULL,
  `poznamky` TEXT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_videny_film_film1_idx` (`film_id` ASC) VISIBLE,
  INDEX `fk_zaznam_pouzivatela_pouzivatel1_idx` (`pouzivatel_id` ASC) VISIBLE,
  UNIQUE INDEX `pouzivatel_id_UNIQUE` (`pouzivatel_id` ASC) VISIBLE,
  UNIQUE INDEX `film_id_UNIQUE` (`film_id` ASC) VISIBLE,
  UNIQUE INDEX `datum_pozretia_UNIQUE` (`cas_pozretia` ASC) VISIBLE,
  CONSTRAINT `fk_videny_film_film1`
    FOREIGN KEY (`film_id`)
    REFERENCES `filmate`.`film` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_zaznam_pouzivatela_pouzivatel1`
    FOREIGN KEY (`pouzivatel_id`)
    REFERENCES `filmate`.`pouzivatel` (`id`)
    ON DELETE cascade
    ON UPDATE cascade)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`filmy_v_zozname`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`filmy_v_zozname` (
  `zoznam_filmov_id` BIGINT NOT NULL,
  `film_id` BIGINT NOT NULL,
  PRIMARY KEY (`zoznam_filmov_id`, `film_id`),
  INDEX `fk_zoznam_filmov_has_film_film1_idx` (`film_id` ASC) VISIBLE,
  INDEX `fk_zoznam_filmov_has_film_zoznam_filmov1_idx` (`zoznam_filmov_id` ASC) VISIBLE,
  CONSTRAINT `fk_zoznam_filmov_has_film_zoznam_filmov1`
    FOREIGN KEY (`zoznam_filmov_id`)
    REFERENCES `filmate`.`zoznam_filmov` (`id`)
    ON DELETE cascade
    ON UPDATE cascade,
  CONSTRAINT `fk_zoznam_filmov_has_film_film1`
    FOREIGN KEY (`film_id`)
    REFERENCES `filmate`.`film` (`id`)
    ON DELETE cascade
    ON UPDATE cascade)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`sprava_zoznamov`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`sprava_zoznamov` (
  `pouzivatel_id` BIGINT NOT NULL,
  `zoznam_filmov_id` BIGINT NOT NULL,
  `vlastnik` TINYINT(1) NOT NULL,
  `zobrazene` TINYINT(1) NOT NULL,
  `zdielane` TINYINT(1) NOT NULL,
  PRIMARY KEY (`pouzivatel_id`, `zoznam_filmov_id`),
  INDEX `fk_zoznam_filmov_has_pouzivatel_pouzivatel1_idx` (`pouzivatel_id` ASC) VISIBLE,
  INDEX `fk_zoznam_filmov_has_pouzivatel_zoznam_filmov1_idx` (`zoznam_filmov_id` ASC) VISIBLE,
  CONSTRAINT `fk_zoznam_filmov_has_pouzivatel_zoznam_filmov1`
    FOREIGN KEY (`zoznam_filmov_id`)
    REFERENCES `filmate`.`zoznam_filmov` (`id`)
    ON DELETE cascade
    ON UPDATE cascade,
  CONSTRAINT `fk_zoznam_filmov_has_pouzivatel_pouzivatel1`
    FOREIGN KEY (`pouzivatel_id`)
    REFERENCES `filmate`.`pouzivatel` (`id`)
    ON DELETE cascade
    ON UPDATE cascade)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`interpret`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`interpret` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `meno` VARCHAR(45) NOT NULL,
  `priezvisko` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `filmate`.`interpreti_vo_filme`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`interpreti_vo_filme` (
  `film_id` BIGINT NOT NULL,
  `interpret_id` BIGINT NOT NULL,
  `rola` ENUM('režisér', 'hudba', 'herec') NOT NULL,
  PRIMARY KEY (`film_id`, `interpret_id`),
  INDEX `fk_film_has_herec_herec1_idx` (`interpret_id` ASC) VISIBLE,
  INDEX `fk_film_has_herec_film1_idx` (`film_id` ASC) VISIBLE,
  CONSTRAINT `fk_film_has_herec_film1`
    FOREIGN KEY (`film_id`)
    REFERENCES `filmate`.`film` (`id`)
    ON DELETE cascade
    ON UPDATE cascade,
  CONSTRAINT `fk_film_has_herec_herec1`
    FOREIGN KEY (`interpret_id`)
    REFERENCES `filmate`.`interpret` (`id`)
    ON DELETE cascade
    ON UPDATE cascade)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
