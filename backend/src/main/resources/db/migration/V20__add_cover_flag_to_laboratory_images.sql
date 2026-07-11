-- Marks which of a laboratory's (up to 3) images is used as the cover photo
-- on the status cards. The first image uploaded for a laboratory is marked
-- as the cover automatically; an admin can change it afterwards.
ALTER TABLE laboratory_images
    ADD COLUMN is_cover BOOLEAN NOT NULL DEFAULT FALSE;

CREATE UNIQUE INDEX uk_laboratory_images_cover
    ON laboratory_images (laboratory_id)
    WHERE is_cover = TRUE;
