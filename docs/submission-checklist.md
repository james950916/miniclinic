# MiniClinic 作業繳交檢查清單

## 必填網址
- GitHub repository URL: https://github.com/james950916/miniclinic
- Render 部署 URL: （請填入）

## Render 驗收前手動檢查
- [ ] `/api/health` 回 200 且含 `status: ok`
- [ ] `/api/doctors` 長度 >= 5
- [ ] `/api/stats` 回傳包含 `totalDoctors`、`totalPatients`、`totalAppointments`、`byStatus`
- [ ] `byStatus.COMPLETED >= 1`
- [ ] `byStatus.CANCELLED >= 1`

## Dashboard 驗收前操作
- [ ] 以醫師帳號登入 `/dashboard`
- [ ] 對一筆 BOOKED 掛號按「看診完成」
- [ ] 對另一筆 BOOKED 掛號按「取消」
