export class DescriptionField {
  id: number;
  value: string;
  overrides: number;
  createdAt: Date;
  updatedAt: Date;

  constructor(id: number, value: string, overrides: number, createdAt: Date, updatedAt: Date) {
    this.id = id;
    this.value = value;
    this.overrides = overrides;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }
}
