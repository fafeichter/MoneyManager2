export class ImportException {
  id: number;
  value: string;
  createdAt: Date;
  updatedAt: Date;

  constructor(id: number, value: string, createdAt: Date, updatedAt: Date) {
    this.id = id;
    this.value = value;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }
}
