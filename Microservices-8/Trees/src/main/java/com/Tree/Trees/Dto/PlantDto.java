package com.Tree.Trees.Dto;

import java.util.Objects;

    public class PlantDto {
        private Long id;
        private String name;
        private String type;
        private String lifespan;
        private String plantCode;

        public PlantDto(Long id, String name, String type, String lifespan, String plantCode) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.lifespan = lifespan;
            this.plantCode = plantCode;
        }

        public PlantDto() {
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getLifespan() {
            return lifespan;
        }

        public void setLifespan(String lifespan) {
            this.lifespan = lifespan;
        }

        public String getPlantCode() {
            return plantCode;
        }

        public void setPlantCode(String plantCode) {
            this.plantCode = plantCode;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            PlantDto plantDto = (PlantDto) o;
            return Objects.equals(id, plantDto.id) && Objects.equals(name, plantDto.name) && Objects.equals(type, plantDto.type) && Objects.equals(lifespan, plantDto.lifespan) && Objects.equals(plantCode, plantDto.plantCode);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name, type, lifespan, plantCode);
        }

        @Override
        public String toString() {
            return "PlantDto{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", type='" + type + '\'' +
                    ", lifespan='" + lifespan + '\'' +
                    ", plantCode='" + plantCode + '\'' +
                    '}';
        }
    }


