-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 03, 2025 at 04:36 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `sekolah`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `id_admin` bigint(20) NOT NULL,
  `is_logged_in` bit(1) NOT NULL,
  `password` varchar(255) DEFAULT NULL,
  `tugas` varchar(255) DEFAULT NULL,
  `username` varchar(255) DEFAULT NULL,
  `id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id_admin`, `is_logged_in`, `password`, `tugas`, `username`, `id`) VALUES
(101, b'0', '123', 'Administrator Sistem', 'admin1', 1),
(102, b'1', '123', 'Staff Administrasi', 'admin2', 2);

-- --------------------------------------------------------

--
-- Table structure for table `guru`
--

CREATE TABLE `guru` (
  `nip` bigint(20) NOT NULL,
  `jadwal_mengajar` varchar(255) DEFAULT NULL,
  `id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `guru`
--

INSERT INTO `guru` (`nip`, `jadwal_mengajar`, `id`) VALUES
(1001, 'Senin: 08:00-10:00, Rabu: 10:00-12:00', 3),
(1002, 'Selasa: 08:00-11:00, Kamis: 09:00-11:00', 4),
(1003, 'Senin: 13:00-15:00, Jumat: 08:00-10:00', 5),
(1004, 'Rabu: 13:00-16:00, Kamis: 13:00-15:00', 6),
(1005, 'Selasa: 13:00-16:00, Jumat: 10:00-12:00', 7),
(1006, 'Senin: 10:00-12:00, Kamis: 08:00-10:00', 8),
(1007, 'Rabu: 08:00-11:00, Jumat: 13:00-15:00', 9),
(1008, 'Selasa: 10:00-12:00, Kamis: 10:00-12:00', 10);

-- --------------------------------------------------------

--
-- Table structure for table `ipa`
--

CREATE TABLE `ipa` (
  `jumlah_lab` int(11) NOT NULL,
  `peminatan_biologi` varchar(255) DEFAULT NULL,
  `peminatan_fisika` varchar(255) DEFAULT NULL,
  `peminatan_kimia` varchar(255) DEFAULT NULL,
  `peralatan_lab` varchar(255) DEFAULT NULL,
  `id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `ipa`
--

INSERT INTO `ipa` (`jumlah_lab`, `peminatan_biologi`, `peminatan_fisika`, `peminatan_kimia`, `peralatan_lab`, `id`) VALUES
(2, 'Biologi Molekuler', 'Fisika Modern', 'Kimia Organik', 'Mikroskop, Tabung Reaksi, Spektrometer', 1),
(3, 'Genetika', 'Mekanika ', 'Organik', 'Mikroskop', 5),
(3, 'Biologi Molekuler', 'Fisika Modern', 'Organik', 'Mikroskop', 9);

-- --------------------------------------------------------

--
-- Table structure for table `ips`
--

CREATE TABLE `ips` (
  `jumlah_ruang_diskusi` varchar(255) DEFAULT NULL,
  `peminatan_ekonomi` varchar(255) DEFAULT NULL,
  `peminatan_geografi` varchar(255) DEFAULT NULL,
  `peminatan_sosiologi` varchar(255) DEFAULT NULL,
  `peralatan_fasilitas` varchar(255) DEFAULT NULL,
  `id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `ips`
--

INSERT INTO `ips` (`jumlah_ruang_diskusi`, `peminatan_ekonomi`, `peminatan_geografi`, `peminatan_sosiologi`, `peralatan_fasilitas`, `id`) VALUES
('3', 'Ekonomi Pembangunan', 'Geografi Regional', 'Sosiologi Pedesaan', 'Peta, Chart Ekonomi, Buku Referensi', 2);

-- --------------------------------------------------------

--
-- Table structure for table `jurusan`
--

CREATE TABLE `jurusan` (
  `id` bigint(20) NOT NULL,
  `angkatan` int(11) NOT NULL,
  `jam_mulai` varchar(255) DEFAULT NULL,
  `jam_selesai` varchar(255) DEFAULT NULL,
  `jumlah_guru` int(11) NOT NULL,
  `jumlah_siswa` int(11) NOT NULL,
  `kapasitas_maks` int(11) NOT NULL,
  `mapel_utama` varchar(255) DEFAULT NULL,
  `nama_jurusan` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `jurusan`
--

INSERT INTO `jurusan` (`id`, `angkatan`, `jam_mulai`, `jam_selesai`, `jumlah_guru`, `jumlah_siswa`, `kapasitas_maks`, `mapel_utama`, `nama_jurusan`) VALUES
(1, 2024, '07:30', '14:30', 4, 15, 30, 'Fisika, Kimia, Biologi', 'IPA 24'),
(2, 2024, '07:30', '14:30', 4, 15, 30, 'Ekonomi, Geografi, Sosiologi', 'IPS 24'),
(5, 2025, '07:00', '13:00', 5, 12, 123, 'Fisika', 'IPA 25'),
(9, 2023, '07:00', '12:30', 5, 80, 100, 'Matematika', 'IPA 23');

-- --------------------------------------------------------

--
-- Table structure for table `kelas`
--

CREATE TABLE `kelas` (
  `id` bigint(20) NOT NULL,
  `nama_kelas` varchar(255) DEFAULT NULL,
  `jurusan_id` bigint(20) DEFAULT NULL,
  `wali_kelas_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kelas`
--

INSERT INTO `kelas` (`id`, `nama_kelas`, `jurusan_id`, `wali_kelas_id`) VALUES
(1, 'X IPA 1', 1, 3),
(2, 'X IPA 2', 1, 4),
(3, 'X IPS 1', 2, 5),
(4, 'X IPS 2', 2, 6),
(5, 'X IPS 1', 2, 3);

-- --------------------------------------------------------

--
-- Table structure for table `kelas_siswa`
--

CREATE TABLE `kelas_siswa` (
  `kelas_id` bigint(20) NOT NULL,
  `siswa_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kelas_siswa`
--

INSERT INTO `kelas_siswa` (`kelas_id`, `siswa_id`) VALUES
(3, 21),
(3, 22),
(3, 23),
(3, 24),
(3, 25),
(3, 33),
(3, 37),
(2, 16),
(2, 17),
(2, 18),
(2, 19),
(2, 20),
(2, 32),
(2, 36),
(2, 40),
(1, 11),
(1, 13),
(1, 15),
(4, 27),
(4, 28),
(4, 29),
(4, 30),
(4, 34),
(4, 38),
(5, 26);

-- --------------------------------------------------------

--
-- Table structure for table `orang`
--

CREATE TABLE `orang` (
  `id` bigint(20) NOT NULL,
  `alamat` varchar(255) DEFAULT NULL,
  `nama` varchar(100) NOT NULL,
  `umur` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `orang`
--

INSERT INTO `orang` (`id`, `alamat`, `nama`, `umur`) VALUES
(1, 'Jl. Merdeka No. 1, Jakarta', 'Ahmad Wijaya', 35),
(2, 'Jl. Sudirman No. 45, Bandung', 'Siti Rahayu', 29),
(3, 'Jl. Gatot Subroto No. 23, Surabaya', 'Budi Santosi', 42),
(4, 'Jl. Thamrin No. 67, Medan', 'Dewi Lestari', 31),
(5, 'Jl. Pahlawan No. 12, Semarang', 'Rudi Hermawan', 38),
(6, 'Jl. Diponegoro No. 89, Yogyakarta', 'Maya Sari', 26),
(7, 'Jl. Ahmad Yani No. 34, Bali', 'Joko Prasetyo', 45),
(8, 'Jl. Sisingamangaraja No. 56, Makassar', 'Linda Wati', 33),
(9, 'Jl. Hayam Wuruk No. 78, Palembang', 'Fajar Nugroho', 29),
(10, 'Jl. Gajah Mada No. 90, Manado', 'Rina Melati', 36),
(11, 'Jl. Merpati No. 11, Jakarta', 'Andi Pratama', 16),
(12, 'Jl. Kenanga No. 22, Bandung', 'Sari Dewi', 17),
(13, 'Jl. Mawar No. 33, Surabaya', 'Rizki Ramadhan', 16),
(14, 'Jl. Melati No. 44, Medan', 'Dian Permata', 17),
(15, 'Jl. Anggrek No. 55, Semarang', 'Firman Syah', 16),
(16, 'Jl. Flamboyan No. 66, Yogyakarta', 'Nina Utami', 17),
(17, 'Jl. Sakura No. 77, Bali', 'Hendra Gunawan', 16),
(18, 'Jl. Tulip No. 88, Makassar', 'Meli Indah', 17),
(19, 'Jl. Lavender No. 99, Palembang', 'Rafi Ahmad', 16),
(20, 'Jl. Sunflower No. 100, Manado', 'Citra Lestari', 17),
(21, 'Jl. Dahlia No. 111, Jakarta', 'Bayu Setiawan', 16),
(22, 'Jl. Teratai No. 122, Bandung', 'Putri Ayu', 17),
(23, 'Jl. Kamboja No. 133, Surabaya', 'Dito Pratama', 16),
(24, 'Jl. Cempaka No. 144, Medan', 'Larasati', 17),
(25, 'Jl. Alamanda No. 155, Semarang', 'Rangga Saputra', 16),
(26, 'Jl. Bougenville No. 166, Yogyakarta', 'Siska Wulandari', 17),
(27, 'Jl. Asoka No. 177, Bali', 'Aldi Fernando', 16),
(28, 'Jl. Kaktus No. 188, Makassar', 'Mira Santoso', 17),
(29, 'Jl. Bambu No. 199, Palembang', 'Rendi Maulana', 16),
(30, 'Jl. Pinus No. 200, Manado', 'Vina Amelia', 17),
(31, 'Jl. Oak No. 211, Jakarta', 'Toni Wijaya', 16),
(32, 'Jl. Maple No. 222, Bandung', 'Wulan Sari', 17),
(33, 'Jl. Cedar No. 233, Surabaya', 'Eko Prasetyo', 16),
(34, 'Jl. Birch No. 244, Medan', 'Ani Rahmawati', 17),
(35, 'Jl. Willow No. 255, Semarang', 'Irfan Hakim', 16),
(36, 'Jl. Palm No. 266, Yogyakarta', 'Desi Anggraini', 17),
(37, 'Jl. Bamboo No. 277, Bali', 'Ryan Perdana', 16),
(38, 'Jl. Fir No. 288, Makassar', 'Maya Puspita', 17),
(39, 'Jl. Spruce No. 299, Palembang', 'Ari Wibowo', 16),
(40, 'Jl. Redwood No. 300, Manado', 'Dina Mariana', 17);

-- --------------------------------------------------------

--
-- Table structure for table `siswa`
--

CREATE TABLE `siswa` (
  `nis` bigint(20) NOT NULL,
  `nilai` double NOT NULL,
  `id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `siswa`
--

INSERT INTO `siswa` (`nis`, `nilai`, `id`) VALUES
(1001, 85.5, 11),
(1002, 78, 12),
(1003, 92.5, 13),
(1004, 88, 14),
(1005, 76.5, 15),
(1006, 95, 16),
(1007, 82.5, 17),
(1008, 79, 18),
(1009, 91.5, 19),
(1010, 84, 20),
(1011, 87.5, 21),
(1012, 89, 22),
(1013, 77.5, 23),
(1014, 93, 24),
(1015, 81.5, 25),
(1016, 86, 26),
(1017, 90.5, 27),
(1018, 83, 28),
(1019, 88.5, 29),
(1020, 94, 30),
(1021, 80.5, 31),
(1022, 75, 32),
(1023, 89.5, 33),
(1024, 82, 34),
(1025, 91, 35),
(1026, 78.5, 36),
(1027, 86.5, 37),
(1028, 90, 38),
(1029, 84.5, 39),
(1030, 87, 40);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `guru`
--
ALTER TABLE `guru`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `ipa`
--
ALTER TABLE `ipa`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `ips`
--
ALTER TABLE `ips`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `jurusan`
--
ALTER TABLE `jurusan`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `kelas`
--
ALTER TABLE `kelas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKrnxsmkppqb8082l52eobhvr8e` (`jurusan_id`),
  ADD KEY `FK3135urygdbxb5t1pscul7ixer` (`wali_kelas_id`);

--
-- Indexes for table `kelas_siswa`
--
ALTER TABLE `kelas_siswa`
  ADD KEY `FKg5ox99dttiski2mx9bo6qe7hb` (`siswa_id`),
  ADD KEY `FKorutfs40yuyjqp517lwj3x40y` (`kelas_id`);

--
-- Indexes for table `orang`
--
ALTER TABLE `orang`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `siswa`
--
ALTER TABLE `siswa`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `jurusan`
--
ALTER TABLE `jurusan`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `kelas`
--
ALTER TABLE `kelas`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `orang`
--
ALTER TABLE `orang`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=49;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `admin`
--
ALTER TABLE `admin`
  ADD CONSTRAINT `FK1otdavt4uwidxh9e8y24q82hg` FOREIGN KEY (`id`) REFERENCES `orang` (`id`);

--
-- Constraints for table `guru`
--
ALTER TABLE `guru`
  ADD CONSTRAINT `FKovnd3yevvtnjfawy2jijxu6js` FOREIGN KEY (`id`) REFERENCES `orang` (`id`);

--
-- Constraints for table `ipa`
--
ALTER TABLE `ipa`
  ADD CONSTRAINT `FK8afccoyfmwsxls43awp0m9oi5` FOREIGN KEY (`id`) REFERENCES `jurusan` (`id`);

--
-- Constraints for table `ips`
--
ALTER TABLE `ips`
  ADD CONSTRAINT `FKrqxh5o1lhu900qua5kqe2krpu` FOREIGN KEY (`id`) REFERENCES `jurusan` (`id`);

--
-- Constraints for table `kelas`
--
ALTER TABLE `kelas`
  ADD CONSTRAINT `FK3135urygdbxb5t1pscul7ixer` FOREIGN KEY (`wali_kelas_id`) REFERENCES `guru` (`id`),
  ADD CONSTRAINT `FKrnxsmkppqb8082l52eobhvr8e` FOREIGN KEY (`jurusan_id`) REFERENCES `jurusan` (`id`);

--
-- Constraints for table `kelas_siswa`
--
ALTER TABLE `kelas_siswa`
  ADD CONSTRAINT `FKg5ox99dttiski2mx9bo6qe7hb` FOREIGN KEY (`siswa_id`) REFERENCES `siswa` (`id`),
  ADD CONSTRAINT `FKorutfs40yuyjqp517lwj3x40y` FOREIGN KEY (`kelas_id`) REFERENCES `kelas` (`id`);

--
-- Constraints for table `siswa`
--
ALTER TABLE `siswa`
  ADD CONSTRAINT `FKdi6ojp9r4duu80wdbs21qouf7` FOREIGN KEY (`id`) REFERENCES `orang` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
