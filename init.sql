-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema filmate
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema filmate
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `filmate` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci ;
USE `filmate` ;

-- -----------------------------------------------------
-- Table `filmate`.`krajina_povodu`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`krajina_povodu` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `krajina` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `krajina` (`krajina` ASC) VISIBLE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`zaner`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`zaner` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `nazov` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`film`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`film` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `nazov` VARCHAR(45) NOT NULL,
  `rok_vydania` YEAR NOT NULL,
  `dlzka_filmu` TIME NOT NULL,
  `zaner_id` BIGINT NOT NULL,
  `krajina_povodu_id` BIGINT NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `unique_film_rok` (`nazov` ASC, `rok_vydania` ASC) VISIBLE,
  INDEX `fk_film_krajina_povodu1_idx` (`krajina_povodu_id` ASC) VISIBLE,
  INDEX `fk_film_žáner1_idx` (`zaner_id` ASC) VISIBLE,
  CONSTRAINT `fk_film_krajina_povodu1`
    FOREIGN KEY (`krajina_povodu_id`)
    REFERENCES `filmate`.`krajina_povodu` (`id`)
    ON UPDATE CASCADE,
  CONSTRAINT `fk_film_žáner1`
    FOREIGN KEY (`zaner_id`)
    REFERENCES `filmate`.`zaner` (`id`)
    ON UPDATE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`zoznam_filmov`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`zoznam_filmov` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `nazov` VARCHAR(45) NOT NULL,
  `popis` TEXT NULL DEFAULT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`filmy_v_zozname`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`filmy_v_zozname` (
  `zoznam_filmov_id` BIGINT NOT NULL,
  `film_id` BIGINT NOT NULL,
  PRIMARY KEY (`zoznam_filmov_id`, `film_id`),
  INDEX `fk_zoznam_filmov_has_film_film1_idx` (`film_id` ASC) VISIBLE,
  INDEX `fk_zoznam_filmov_has_film_zoznam_filmov1_idx` (`zoznam_filmov_id` ASC) VISIBLE,
  CONSTRAINT `fk_zoznam_filmov_has_film_film1`
    FOREIGN KEY (`film_id`)
    REFERENCES `filmate`.`film` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_zoznam_filmov_has_film_zoznam_filmov1`
    FOREIGN KEY (`zoznam_filmov_id`)
    REFERENCES `filmate`.`zoznam_filmov` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`interpret`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`interpret` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `meno` VARCHAR(45) NOT NULL,
  `priezvisko` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`interpreti_vo_filme`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`interpreti_vo_filme` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `film_id` BIGINT NOT NULL,
  `interpret_id` BIGINT NOT NULL,
  `rola` ENUM('REZISER', 'HUDBA', 'HEREC') NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `uc_film_interpret_rola` (`film_id` ASC, `interpret_id` ASC, `rola` ASC) VISIBLE,
  INDEX `fk_film_has_herec_herec1_idx` (`interpret_id` ASC) VISIBLE,
  INDEX `fk_film_has_herec_film1_idx` (`film_id` ASC) VISIBLE,
  CONSTRAINT `fk_film_has_herec_film1`
    FOREIGN KEY (`film_id`)
    REFERENCES `filmate`.`film` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_film_has_herec_herec1`
    FOREIGN KEY (`interpret_id`)
    REFERENCES `filmate`.`interpret` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`pouzivatel`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`pouzivatel` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(45) NOT NULL,
  `heslo` VARCHAR(60) NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `username_UNIQUE` (`username` ASC) VISIBLE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`sprava_zoznamov`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`sprava_zoznamov` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `pouzivatel_id` BIGINT NOT NULL,
  `zoznam_filmov_id` BIGINT NOT NULL,
  `vlastnik` TINYINT(1) NOT NULL,
  `zobrazene` TINYINT(1) NOT NULL,
  `zdielane` TINYINT(1) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `unique_pouzivatel_zoznam` (`pouzivatel_id` ASC, `zoznam_filmov_id` ASC) VISIBLE,
  INDEX `fk_zoznam_filmov_has_pouzivatel_pouzivatel1_idx` (`pouzivatel_id` ASC) VISIBLE,
  INDEX `fk_zoznam_filmov_has_pouzivatel_zoznam_filmov1_idx` (`zoznam_filmov_id` ASC) VISIBLE,
  CONSTRAINT `fk_zoznam_filmov_has_pouzivatel_pouzivatel1`
    FOREIGN KEY (`pouzivatel_id`)
    REFERENCES `filmate`.`pouzivatel` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_zoznam_filmov_has_pouzivatel_zoznam_filmov1`
    FOREIGN KEY (`zoznam_filmov_id`)
    REFERENCES `filmate`.`zoznam_filmov` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `filmate`.`videny_film`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `filmate`.`videny_film` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `pouzivatel_id` BIGINT NOT NULL,
  `film_id` BIGINT NOT NULL,
  `datum_pozretia` DATE NOT NULL,
  `hodnotenie` INT(10) UNSIGNED ZEROFILL NULL DEFAULT NULL,
  `poznamky` TEXT NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `unique_videny_film` (`pouzivatel_id` ASC, `film_id` ASC, `datum_pozretia` ASC) VISIBLE,
  INDEX `fk_videny_film_film1_idx` (`film_id` ASC) VISIBLE,
  INDEX `fk_zaznam_pouzivatela_pouzivatel1_idx` (`pouzivatel_id` ASC) VISIBLE,
  CONSTRAINT `fk_videny_film_film1`
    FOREIGN KEY (`film_id`)
    REFERENCES `filmate`.`film` (`id`),
  CONSTRAINT `fk_zaznam_pouzivatela_pouzivatel1`
    FOREIGN KEY (`pouzivatel_id`)
    REFERENCES `filmate`.`pouzivatel` (`id`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

use filmate;

insert into zaner (nazov) values
('Akčný'),
('Dobrodružný'),
('Animovaný'),
('Dokumentárny'),
('Dráma'),
('Fantasy'),
('Historický'),
('Horor'),
('Komédia'),
('Krimi'),
('Mysteriózny'),
('Romantický'),
('Sci-Fi'),
('Thriller'),
('Vojnový'),
('Western'),
('Rozprávka'),
('Rodinný');

insert ignore into krajina_povodu (krajina) VALUES
('Afganistan'),
('Albánsko'),
('Alžírsko'),
('Andorra'),
('Angola'),
('Antigua a Barbuda'),
('Argentína'),
('Arménsko'),
('Austrália'),
('Rakúsko'),
('Azerbajdžan'),
('Bahamy'),
('Bahrajn'),
('Bangladéš'),
('Barbados'),
('Bielorusko'),
('Belgicko'),
('Belize'),
('Benin'),
('Bhután'),
('Bolívia'),
('Bosna a Hercegovina'),
('Botswana'),
('Brazília'),
('Brunej'),
('Bulharsko'),
('Burkina Faso'),
('Burundi'),
('Kapverdy'),
('Kambodža'),
('Kamerun'),
('Kanada'),
('Stredoafrická republika'),
('Čad'),
('Čile'),
('Čína'),
('Kolumbia'),
('Komory'),
('Konžská demokratická republika'),
('Konžská republika'),
('Kostarika'),
('Chorvátsko'),
('Kuba'),
('Cyprus'),
('Česko'),
('Dánsko'),
('Džibutsko'),
('Dominika'),
('Dominikánska republika'),
('Ekvádor'),
('Egypt'),
('Salvádor'),
('Rovníková Guinea'),
('Eritrea'),
('Estónsko'),
('Eswatini'),
('Etiópia'),
('Fidži'),
('Fínsko'),
('Francúzsko'),
('Gabon'),
('Gambia'),
('Gruzínsko'),
('Nemecko'),
('Ghana'),
('Grécko'),
('Grenada'),
('Guatemala'),
('Guinea'),
('Guinea-Bissau'),
('Guyana'),
('Haiti'),
('Honduras'),
('Maďarsko'),
('Island'),
('India'),
('Indonézia'),
('Irán'),
('Irak'),
('Írsko'),
('Izrael'),
('Taliansko'),
('Jamajka'),
('Japonsko'),
('Jordánsko'),
('Kazachstan'),
('Keňa'),
('Kiribati'),
('Severná Kórea'),
('Južná Kórea'),
('Kosovo'),
('Kuvajt'),
('Kirgizsko'),
('Laos'),
('Lotyšsko'),
('Libanon'),
('Lesotho'),
('Libéria'),
('Líbya'),
('Lichtenštajnsko'),
('Litva'),
('Luxembursko'),
('Madagaskar'),
('Malawi'),
('Malajzia'),
('Maldivy'),
('Mali'),
('Malta'),
('Marshallove ostrovy'),
('Mauritánia'),
('Maurícius'),
('Mexiko'),
('Mikronézia'),
('Moldavsko'),
('Monako'),
('Mongolsko'),
('Čierna Hora'),
('Maroko'),
('Mozambik'),
('Mjanmarsko'),
('Namíbia'),
('Nauru'),
('Nepál'),
('Holandsko'),
('Nový Zéland'),
('Nikaragua'),
('Niger'),
('Nigéria'),
('Severné Macedónsko'),
('Nórsko'),
('Omán'),
('Pakistan'),
('Palau'),
('Panama'),
('Papua-Nová Guinea'),
('Paraguaj'),
('Peru'),
('Filipíny'),
('Poľsko'),
('Portugalsko'),
('Katar'),
('Rumunsko'),
('Rusko'),
('Rwanda'),
('Svätý Krištof a Nevis'),
('Svätá Lucia'),
('Svätý Vincent a Grenadíny'),
('Samoa'),
('San Maríno'),
('Svätý Tomáš a Princov ostrov'),
('Saudská Arábia'),
('Senegal'),
('Srbsko'),
('Seychely'),
('Sierra Leone'),
('Singapur'),
('Slovensko'),
('Slovinsko'),
('Šalamúnove ostrovy'),
('Somálsko'),
('Južná Afrika'),
('Južný Sudán'),
('Španielsko'),
('Srí Lanka'),
('Sudán'),
('Surinam'),
('Švédsko'),
('Švajčiarsko'),
('Sýria'),
('Taiwan'),
('Tadžikistan'),
('Tanzánia'),
('Thajsko'),
('Východný Timor'),
('Togo'),
('Tonga'),
('Trinidad a Tobago'),
('Tunisko'),
('Turecko'),
('Turkménsko'),
('Tuvalu'),
('Uganda'),
('Ukrajina'),
('Spojené arabské emiráty'),
('Spojené kráľovstvo'),
('Spojené štáty'),
('Uruguaj'),
('Uzbekistan'),
('Vanuatu'),
('Vatikán'),
('Venezuela'),
('Vietnam'),
('Jemen'),
('Zambia'),
('Zimbabwe');