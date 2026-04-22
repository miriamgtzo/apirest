-- Table: public.users

CREATE TABLE IF NOT EXISTS public.users
(
    id uuid NOT NULL,
    password character varying(255) COLLATE pg_catalog."default" NOT NULL,
    last_login timestamp with time zone,
    first_name character varying(255) COLLATE pg_catalog."default" NOT NULL,
    last_name character varying(255) COLLATE pg_catalog."default" NOT NULL,
    is_active boolean NOT NULL,
    date_joined timestamp with time zone NOT NULL,
    created_at timestamp with time zone NOT NULL,
    modified_at timestamp with time zone NOT NULL,
    is_deleted boolean NOT NULL,
    deleted_at timestamp with time zone,
    username character varying(255) COLLATE pg_catalog."default" NOT NULL,
    email character varying(255) COLLATE pg_catalog."default",
    profile_pricture character varying(100) COLLATE pg_catalog."default",
    email_verified boolean NOT NULL,
    email_verified_at timestamp with time zone,
    nationality character varying(255) COLLATE pg_catalog."default",
    occupation character varying(255) COLLATE pg_catalog."default",
    date_of_birth date,
    contact_phone_number character varying(255) COLLATE pg_catalog."default",
    gender character varying(255) COLLATE pg_catalog."default",
    address character varying(255) COLLATE pg_catalog."default",
    address_numer character varying(25) COLLATE pg_catalog."default",
    address_interior_number character varying(255) COLLATE pg_catalog."default",
    address_complement character varying(255) COLLATE pg_catalog."default",
    address_neighborhood character varying(255) COLLATE pg_catalog."default",
    address_zip_code character varying(255) COLLATE pg_catalog."default",
    address_city character varying(255) COLLATE pg_catalog."default",
    address_state character varying(255) COLLATE pg_catalog."default",
    role character varying(255) COLLATE pg_catalog."default",
    address_number character varying(255) COLLATE pg_catalog."default",
    is_superuser boolean NOT NULL,
    profile_picture character varying(255) COLLATE pg_catalog."default",
    CONSTRAINT users_pkey PRIMARY KEY (id)
)

-- Table: public.products

CREATE TABLE IF NOT EXISTS public.products
(
    id uuid NOT NULL,
    created_at timestamp with time zone NOT NULL,
    modified_at timestamp with time zone NOT NULL,
    is_deleted boolean NOT NULL,
    deleted_at timestamp with time zone,
    type character varying(255) COLLATE pg_catalog."default" NOT NULL,
    name character varying(255) COLLATE pg_catalog."default" NOT NULL,
    price real NOT NULL,
    status boolean NOT NULL,
    description character varying(255) COLLATE pg_catalog."default",
    product_key character varying(255) COLLATE pg_catalog."default",
    image_link character varying(255) COLLATE pg_catalog."default"
)

-- Table: public.token_blacklist

CREATE TABLE IF NOT EXISTS public.token_blacklist
(
    id uuid NOT NULL,
    jti character varying(255) NOT NULL,
    user_id uuid NOT NULL,
    revoked_at timestamp with time zone NOT NULL,
    expires_at timestamp with time zone NOT NULL,
    reason text,
    CONSTRAINT token_blacklist_pkey PRIMARY KEY (id)
)