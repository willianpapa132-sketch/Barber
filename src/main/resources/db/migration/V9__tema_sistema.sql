ALTER TABLE configuracao_barbearia ADD COLUMN tema_sistema VARCHAR(5) NOT NULL DEFAULT 'LIGHT' CHECK (tema_sistema IN ('LIGHT', 'DARK'));
