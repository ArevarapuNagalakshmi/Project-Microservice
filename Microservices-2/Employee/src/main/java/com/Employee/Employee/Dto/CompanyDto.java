package com.Employee.Employee.Dto;

import java.util.Objects;

public class CompanyDto {
        private Long id;
        private String name;
        private String role;
        private String position;
        private String companyCode;

        public CompanyDto(Long id, String name, String role, String position, String companyCode) {
            this.id = id;
            this.name = name;
            this.role = role;
            this.position = position;
            this.companyCode = companyCode;
        }

        public CompanyDto() {
            super();
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            CompanyDto that = (CompanyDto) o;
            return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(role, that.role) && Objects.equals(position, that.position) && Objects.equals(companyCode, that.companyCode);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name, role, position, companyCode);
        }

        @Override
        public String toString() {
            return "CompanyDto{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", role='" + role + '\'' +
                    ", position='" + position + '\'' +
                    ", companyCode='" + companyCode + '\'' +
                    '}';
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

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getPosition() {
            return position;
        }

        public void setPosition(String position) {
            this.position = position;
        }

        public String getCompanyCode() {
            return companyCode;
        }

        public void setCompanyCode(String companyCode) {
            this.companyCode = companyCode;
        }
    }


