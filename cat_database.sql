-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Apr 24, 2025 at 05:06 AM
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
-- Database: `cat_database`
--

-- --------------------------------------------------------

--
-- Table structure for table `answer`
--

CREATE TABLE `answer` (
  `answer_id` int(11) NOT NULL,
  `question_id` int(11) NOT NULL,
  `answer_text` text NOT NULL,
  `is_correct` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `answer`
--

INSERT INTO `answer` (`answer_id`, `question_id`, `answer_text`, `is_correct`) VALUES
(1, 1, 'Siamese', 1),
(2, 1, 'Persian', 0),
(3, 1, 'Maine Coon', 0),
(4, 1, 'Bengal', 0),
(5, 2, 'Maine Coon', 1),
(6, 2, 'Bengal', 0),
(7, 2, 'Siamese', 0),
(8, 2, 'Persian', 0),
(9, 3, '12-17 years', 1),
(10, 3, '8-10 years', 0),
(11, 3, '18-20 years', 0),
(12, 3, '7-9 years', 0),
(13, 4, 'Scottish Fold', 1),
(14, 4, 'Siamese', 0),
(15, 4, 'Bengal', 0),
(16, 4, 'Sphynx', 0),
(17, 5, 'Sphynx', 1),
(18, 5, 'Bengal', 0),
(19, 5, 'Ragdoll', 0),
(20, 5, 'Persian', 0),
(21, 6, 'Dental Disease', 1),
(22, 6, 'Kidney Disease', 0),
(23, 6, 'Heart Disease', 0),
(24, 6, 'Obesity', 0),
(25, 7, 'Wheezing, coughing, difficulty breathing', 1),
(26, 7, 'Increased thirst and urination', 0),
(27, 7, 'Weight gain and lethargy', 0),
(28, 7, 'Bad breath, difficulty eating', 0),
(29, 8, 'Scottish Fold', 1),
(30, 8, 'Siamese', 0),
(31, 8, 'Maine Coon', 0),
(32, 8, 'Persian', 0),
(33, 9, 'Hyperthyroidism', 1),
(34, 9, 'Dental Disease', 0),
(35, 9, 'Kidney Disease', 0),
(36, 9, 'Feline Asthma', 0),
(37, 10, 'Limping, difficulty jumping, reduced activity', 1),
(38, 10, 'Coughing and wheezing', 0),
(39, 10, 'Weight gain and increased appetite', 0),
(40, 10, 'Bad breath and tooth loss', 0),
(41, 11, 'Weekly', 1),
(42, 11, 'Daily', 0),
(43, 11, 'Monthly', 0),
(44, 11, 'Never - they groom themselves', 0),
(45, 12, 'High-protein diet with adequate exercise', 1),
(46, 12, 'Low-protein diet with limited exercise', 0),
(47, 12, 'Carbohydrate-rich diet', 0),
(48, 12, 'Vegetarian diet', 0),
(49, 13, 'Scottish Fold', 1),
(50, 13, 'Siamese', 0),
(51, 13, 'Maine Coon', 0),
(52, 13, 'Bengal', 0),
(53, 14, 'Weekly bathing and skin moisturizing', 1),
(54, 14, 'Specialized hairball treatments', 0),
(55, 14, 'Limited exposure to sunlight', 0),
(56, 14, 'Cold weather protection only', 0),
(57, 15, 'Portion-controlled diet to prevent obesity', 1),
(58, 15, 'Unlimited access to food', 0),
(59, 15, 'High carbohydrate diet', 0),
(60, 15, 'Dairy-rich diet', 0),
(61, 16, 'Siamese', 1),
(62, 16, 'Scottish Fold', 0),
(63, 16, 'Maine Coon', 0),
(64, 16, 'Persian', 0),
(65, 17, 'Active', 1),
(66, 17, 'Independent', 0),
(67, 17, 'Vocal', 0),
(68, 17, 'Playful', 0),
(69, 18, 'Affectionate', 1),
(70, 18, 'Social', 0),
(71, 18, 'Playful', 0),
(72, 18, 'Intelligent', 0),
(73, 19, 'Ragdoll', 1),
(74, 19, 'Bengal', 0),
(75, 19, 'Sphynx', 0),
(76, 19, 'Maine Coon', 0),
(77, 20, 'Intelligent', 1),
(78, 20, 'Active', 0),
(79, 20, 'Social', 0),
(80, 20, 'Vocal', 0),
(81, 21, 'High-protein diet with taurine supplements', 1),
(82, 21, 'Low-protein diet with fiber supplements', 0),
(83, 21, 'Grain-based diet with limited protein', 0),
(84, 21, 'Dairy-rich diet with calcium supplements', 0),
(85, 22, 'Balanced diet with attention to kidney health', 1),
(86, 22, 'High-carbohydrate diet with limited protein', 0),
(87, 22, 'Unlimited food throughout the day', 0),
(88, 22, 'Low-calorie diet regardless of activity', 0),
(89, 23, 'Controlled portions to prevent obesity', 1),
(90, 23, 'Unlimited access to food', 0),
(91, 23, 'Increased carbohydrate intake', 0),
(92, 23, 'Reduced water consumption', 0),
(93, 24, 'High-protein diet with plenty of exercise', 1),
(94, 24, 'Low-calorie diet with limited protein', 0),
(95, 24, 'Carbohydrate-focused diet', 0),
(96, 24, 'Fat-restricted diet with minimal protein', 0),
(97, 25, 'Dairy-rich diet', 1),
(98, 25, 'High-quality protein sources', 0),
(99, 25, 'Adequate hydration', 0),
(100, 25, 'Portion control', 0);

-- --------------------------------------------------------

--
-- Table structure for table `breed_health_issue`
--

CREATE TABLE `breed_health_issue` (
  `breed_id` int(11) NOT NULL,
  `issue_id` int(11) NOT NULL,
  `prevalence` float NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `breed_health_issue`
--

INSERT INTO `breed_health_issue` (`breed_id`, `issue_id`, `prevalence`) VALUES
(1, 1, 0.15),
(1, 3, 0.1),
(2, 3, 0.15),
(3, 1, 0.18),
(3, 2, 0.25),
(4, 5, 0.08),
(5, 4, 0.2),
(6, 5, 0.14),
(6, 7, 0.25),
(7, 4, 0.12),
(10, 4, 0.71);

-- --------------------------------------------------------

--
-- Table structure for table `breed_tendency`
--

CREATE TABLE `breed_tendency` (
  `breed_id` int(11) NOT NULL,
  `tendency_id` int(11) NOT NULL,
  `intensity` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `breed_tendency`
--

INSERT INTO `breed_tendency` (`breed_id`, `tendency_id`, `intensity`) VALUES
(1, 2, 5),
(1, 3, 4),
(2, 1, 4),
(3, 4, 4),
(4, 3, 5),
(5, 5, 5),
(6, 3, 5),
(7, 5, 5),
(10, 6, 5);

-- --------------------------------------------------------

--
-- Table structure for table `care_information`
--

CREATE TABLE `care_information` (
  `care_id` int(11) NOT NULL,
  `breed_id` int(11) NOT NULL,
  `grooming_needs` text DEFAULT NULL,
  `diet_recommendations` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `care_information`
--

INSERT INTO `care_information` (`care_id`, `breed_id`, `grooming_needs`, `diet_recommendations`) VALUES
(1, 1, 'Weekly brushing', 'Balanced diet with high-quality protein'),
(2, 2, 'Regular brushing to prevent matting', 'High-protein diet with taurine supplements'),
(3, 3, 'Daily brushing and regular baths', 'Portion-controlled diet to prevent obesity'),
(4, 4, 'Twice weekly brushing', 'Balanced diet with attention to kidney health'),
(5, 5, 'Weekly brushing', 'High-protein diet with adequate exercise'),
(6, 6, 'Weekly brushing, special attention to ear cleaning', 'Controlled diet to maintain joint health'),
(7, 7, 'Weekly bathing and skin moisturizing', 'Balanced diet with adequate calories'),
(10, 10, 'Space Brush', 'Planets');

-- --------------------------------------------------------

--
-- Table structure for table `cat_breed`
--

CREATE TABLE `cat_breed` (
  `breed_id` int(11) NOT NULL,
  `breed_name` varchar(100) NOT NULL,
  `origin` varchar(100) DEFAULT NULL,
  `life_expectancy` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `cat_breed`
--

INSERT INTO `cat_breed` (`breed_id`, `breed_name`, `origin`, `life_expectancy`) VALUES
(1, 'Siamese', 'Thailand', '12-15 years'),
(2, 'Maine Coon', 'United States', '12-15 years'),
(3, 'Persian', 'Persia/Iran', '12-17 years'),
(4, 'Ragdoll', 'United States', '12-17 years'),
(5, 'Bengal', 'United States', '12-16 years'),
(6, 'Scottish Fold', 'Scotland', '11-14 years'),
(7, 'Sphynx', 'Canada', '8-14 years'),
(10, 'glorp', 'Adorama B12', '1000+');

-- --------------------------------------------------------

--
-- Table structure for table `cat_tendency`
--

CREATE TABLE `cat_tendency` (
  `tendency_id` int(11) NOT NULL,
  `tendency_name` varchar(100) NOT NULL,
  `description` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `cat_tendency`
--

INSERT INTO `cat_tendency` (`tendency_id`, `tendency_name`, `description`) VALUES
(1, 'Playful', 'Enjoys interactive play and toys'),
(2, 'Vocal', 'Tends to meow and vocalize frequently'),
(3, 'Affectionate', 'Seeks human attention and enjoys cuddling'),
(4, 'Independent', 'Prefers personal space and autonomy'),
(5, 'Active', 'High energy level and requires exercise'),
(6, 'Intelligent', 'Quick to learn and problem-solve'),
(7, 'Social', 'Friendly with strangers and other pets');

-- --------------------------------------------------------

--
-- Table structure for table `health_issue`
--

CREATE TABLE `health_issue` (
  `issue_id` int(11) NOT NULL,
  `issue_name` varchar(100) NOT NULL,
  `description` text DEFAULT NULL,
  `symptoms` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `health_issue`
--

INSERT INTO `health_issue` (`issue_id`, `issue_name`, `description`, `symptoms`) VALUES
(1, 'Feline Asthma', 'Respiratory condition affecting cats', 'Wheezing, coughing, difficulty breathing'),
(2, 'Dental Disease', 'Periodontal disease affecting teeth and gums', 'Bad breath, difficulty eating, tooth loss'),
(3, 'Kidney Disease', 'Chronic kidney disease common in older cats', 'Increased thirst, weight loss, lethargy'),
(4, 'Obesity', 'Excess body weight causing health issues', 'Weight gain, difficulty moving, lethargy'),
(5, 'Heart Disease', 'Various cardiovascular conditions', 'Lethargy, difficulty breathing, coughing'),
(6, 'Hyperthyroidism', 'Overproduction of thyroid hormones', 'Weight loss, increased appetite, hyperactivity, vomiting'),
(7, 'Arthritis', 'Inflammation of joints causing pain', 'Limping, difficulty jumping, reduced activity, stiffness');

-- --------------------------------------------------------

--
-- Table structure for table `question`
--

CREATE TABLE `question` (
  `question_id` int(11) NOT NULL,
  `quiz_id` int(11) NOT NULL,
  `question_text` text NOT NULL,
  `question_type` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `question`
--

INSERT INTO `question` (`question_id`, `quiz_id`, `question_text`, `question_type`) VALUES
(1, 1, 'Which cat breed originated from Thailand?', 'multiple_choice'),
(2, 1, 'Which cat breed is known for its large size and tufted ears?', 'multiple_choice'),
(3, 1, 'What is the typical life expectancy of a Ragdoll cat?', 'multiple_choice'),
(4, 1, 'Which breed is characterized by folded ears?', 'multiple_choice'),
(5, 1, 'Which cat breed has a hairless appearance?', 'multiple_choice'),
(6, 2, 'Which health issue is particularly common in Persian cats?', 'multiple_choice'),
(7, 2, 'What are symptoms of Feline Asthma?', 'multiple_choice'),
(8, 2, 'Which cat breed has a higher prevalence of heart disease?', 'multiple_choice'),
(9, 2, 'Which health condition is characterized by overproduction of thyroid hormones?', 'multiple_choice'),
(10, 2, 'What are common symptoms of arthritis in cats?', 'multiple_choice'),
(11, 3, 'How often should Siamese cats be brushed?', 'multiple_choice'),
(12, 3, 'What type of diet is recommended for Bengal cats?', 'multiple_choice'),
(13, 3, 'Which cat breed requires special attention to ear cleaning?', 'multiple_choice'),
(14, 3, 'What is an important aspect of caring for a Sphynx cat?', 'multiple_choice'),
(15, 3, 'Which diet recommendation is appropriate for Persian cats?', 'multiple_choice'),
(16, 4, 'Which cat breed is known for being highly vocal?', 'multiple_choice'),
(17, 4, 'What behavior tendency is rated highest in Bengal cats?', 'multiple_choice'),
(18, 4, 'Which tendency description matches \"Seeks human attention and enjoys cuddling\"?', 'multiple_choice'),
(19, 4, 'Which cat breed scores highly on affection?', 'multiple_choice'),
(20, 4, 'Which behavior tendency is characterized by \"Quick to learn and problem-solve\"?', 'multiple_choice'),
(21, 5, 'What diet is recommended for Maine Coon cats?', 'multiple_choice'),
(22, 5, 'Which dietary approach is important for Ragdoll cats?', 'multiple_choice'),
(23, 5, 'What nutritional consideration is important for older cats?', 'multiple_choice'),
(24, 5, 'What type of diet is recommended for active breeds like Bengal?', 'multiple_choice'),
(25, 5, 'Which of these is NOT recommended in cat nutrition?', 'multiple_choice');

-- --------------------------------------------------------

--
-- Table structure for table `quiz`
--

CREATE TABLE `quiz` (
  `quiz_id` int(11) NOT NULL,
  `quiz_name` varchar(100) NOT NULL,
  `description` text DEFAULT NULL,
  `difficulty_level` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `quiz`
--

INSERT INTO `quiz` (`quiz_id`, `quiz_name`, `description`, `difficulty_level`) VALUES
(1, 'Cat Breed Basics', 'Test your knowledge about different cat breeds', 'Beginner'),
(2, 'Feline Health', 'Quiz about common cat health issues', 'Intermediate'),
(3, 'Cat Care Essentials', 'Test your knowledge about proper cat care', 'Beginner'),
(4, 'Cat Behavior Expert', 'Advanced quiz on feline behavior and psychology', 'Advanced'),
(5, 'Cat Nutrition Basics', 'Learn about proper feline nutrition and dietary needs', 'Beginner');

-- --------------------------------------------------------

--
-- Table structure for table `quiz_result`
--

CREATE TABLE `quiz_result` (
  `result_id` int(11) NOT NULL,
  `quiz_id` int(11) NOT NULL,
  `score` float NOT NULL,
  `date_completed` datetime NOT NULL,
  `user_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `quiz_result`
--

INSERT INTO `quiz_result` (`result_id`, `quiz_id`, `score`, `date_completed`, `user_id`) VALUES
(1, 1, 80, '2025-04-10 14:23:00', 2),
(2, 2, 60, '2025-04-10 15:45:15', 2),
(3, 3, 100, '2025-04-11 09:30:42', 2),
(4, 2, 40, '2025-04-12 21:51:52', NULL),
(5, 3, 40, '2025-04-12 21:52:05', NULL),
(6, 3, 20, '2025-04-12 21:52:16', NULL),
(7, 5, 60, '2025-04-12 22:16:23', NULL),
(8, 5, 100, '2025-04-12 22:16:31', NULL),
(9, 1, 100, '2025-04-12 23:50:18', NULL),
(10, 1, 100, '2025-04-12 23:50:31', NULL),
(11, 2, 100, '2025-04-12 23:55:53', NULL),
(12, 1, 100, '2025-04-13 20:25:24', NULL),
(13, 2, 100, '2025-04-13 20:27:25', NULL),
(14, 2, 20, '2025-04-13 20:29:44', NULL),
(15, 2, 0, '2025-04-13 20:30:01', NULL),
(16, 1, 60, '2025-04-13 20:36:31', NULL),
(17, 1, 60, '2025-04-13 20:58:33', NULL),
(18, 1, 0, '2025-04-13 21:12:52', NULL),
(19, 2, 20, '2025-04-15 04:10:00', NULL),
(20, 1, 20, '2025-04-15 04:21:58', NULL),
(21, 1, 0, '2025-04-15 04:29:10', NULL),
(22, 1, 20, '2025-04-15 04:29:18', NULL),
(23, 1, 60, '2025-04-15 19:35:48', NULL),
(24, 1, 20, '2025-04-15 20:16:57', NULL),
(25, 1, 20, '2025-04-15 21:04:31', NULL),
(26, 1, 0, '2025-04-15 21:04:41', NULL),
(27, 1, 40, '2025-04-15 22:07:31', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `role`
--

CREATE TABLE `role` (
  `role_id` int(11) NOT NULL,
  `role_name` varchar(20) NOT NULL,
  `description` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `role`
--

INSERT INTO `role` (`role_id`, `role_name`, `description`) VALUES
(1, 'ADMIN', 'Administrator with full access'),
(2, 'USER', 'Regular user with limited access');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `user_id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `first_name` varchar(50) DEFAULT NULL,
  `last_name` varchar(50) DEFAULT NULL,
  `creation_date` datetime NOT NULL DEFAULT current_timestamp(),
  `last_login` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`user_id`, `username`, `password`, `email`, `first_name`, `last_name`, `creation_date`, `last_login`) VALUES
(1, 'admin', 'admin123', 'admin@cationary.com', 'Admin', 'User', '2025-04-15 20:53:08', '2025-04-19 04:31:08'),
(2, 'user', 'user123', 'user@cationary.com', 'Regular', 'User', '2025-04-15 20:53:08', '2025-04-15 22:08:13');

-- --------------------------------------------------------

--
-- Table structure for table `user_role`
--

CREATE TABLE `user_role` (
  `user_id` int(11) NOT NULL,
  `role_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_role`
--

INSERT INTO `user_role` (`user_id`, `role_id`) VALUES
(1, 1),
(2, 2);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `answer`
--
ALTER TABLE `answer`
  ADD PRIMARY KEY (`answer_id`),
  ADD KEY `question_id` (`question_id`);

--
-- Indexes for table `breed_health_issue`
--
ALTER TABLE `breed_health_issue`
  ADD PRIMARY KEY (`breed_id`,`issue_id`),
  ADD KEY `issue_id` (`issue_id`);

--
-- Indexes for table `breed_tendency`
--
ALTER TABLE `breed_tendency`
  ADD PRIMARY KEY (`breed_id`,`tendency_id`),
  ADD KEY `tendency_id` (`tendency_id`);

--
-- Indexes for table `care_information`
--
ALTER TABLE `care_information`
  ADD PRIMARY KEY (`care_id`),
  ADD KEY `breed_id` (`breed_id`);

--
-- Indexes for table `cat_breed`
--
ALTER TABLE `cat_breed`
  ADD PRIMARY KEY (`breed_id`);

--
-- Indexes for table `cat_tendency`
--
ALTER TABLE `cat_tendency`
  ADD PRIMARY KEY (`tendency_id`);

--
-- Indexes for table `health_issue`
--
ALTER TABLE `health_issue`
  ADD PRIMARY KEY (`issue_id`);

--
-- Indexes for table `question`
--
ALTER TABLE `question`
  ADD PRIMARY KEY (`question_id`),
  ADD KEY `quiz_id` (`quiz_id`);

--
-- Indexes for table `quiz`
--
ALTER TABLE `quiz`
  ADD PRIMARY KEY (`quiz_id`);

--
-- Indexes for table `quiz_result`
--
ALTER TABLE `quiz_result`
  ADD PRIMARY KEY (`result_id`),
  ADD KEY `quiz_id` (`quiz_id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `role`
--
ALTER TABLE `role`
  ADD PRIMARY KEY (`role_id`),
  ADD UNIQUE KEY `role_name` (`role_name`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indexes for table `user_role`
--
ALTER TABLE `user_role`
  ADD PRIMARY KEY (`user_id`,`role_id`),
  ADD KEY `role_id` (`role_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `answer`
--
ALTER TABLE `answer`
  MODIFY `answer_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=101;

--
-- AUTO_INCREMENT for table `care_information`
--
ALTER TABLE `care_information`
  MODIFY `care_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `cat_breed`
--
ALTER TABLE `cat_breed`
  MODIFY `breed_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `cat_tendency`
--
ALTER TABLE `cat_tendency`
  MODIFY `tendency_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `health_issue`
--
ALTER TABLE `health_issue`
  MODIFY `issue_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `question`
--
ALTER TABLE `question`
  MODIFY `question_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `quiz`
--
ALTER TABLE `quiz`
  MODIFY `quiz_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `quiz_result`
--
ALTER TABLE `quiz_result`
  MODIFY `result_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- AUTO_INCREMENT for table `role`
--
ALTER TABLE `role`
  MODIFY `role_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `answer`
--
ALTER TABLE `answer`
  ADD CONSTRAINT `answer_ibfk_1` FOREIGN KEY (`question_id`) REFERENCES `question` (`question_id`) ON DELETE CASCADE;

--
-- Constraints for table `breed_health_issue`
--
ALTER TABLE `breed_health_issue`
  ADD CONSTRAINT `breed_health_issue_ibfk_1` FOREIGN KEY (`breed_id`) REFERENCES `cat_breed` (`breed_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `breed_health_issue_ibfk_2` FOREIGN KEY (`issue_id`) REFERENCES `health_issue` (`issue_id`) ON DELETE CASCADE;

--
-- Constraints for table `breed_tendency`
--
ALTER TABLE `breed_tendency`
  ADD CONSTRAINT `breed_tendency_ibfk_1` FOREIGN KEY (`breed_id`) REFERENCES `cat_breed` (`breed_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `breed_tendency_ibfk_2` FOREIGN KEY (`tendency_id`) REFERENCES `cat_tendency` (`tendency_id`) ON DELETE CASCADE;

--
-- Constraints for table `care_information`
--
ALTER TABLE `care_information`
  ADD CONSTRAINT `care_information_ibfk_1` FOREIGN KEY (`breed_id`) REFERENCES `cat_breed` (`breed_id`) ON DELETE CASCADE;

--
-- Constraints for table `question`
--
ALTER TABLE `question`
  ADD CONSTRAINT `question_ibfk_1` FOREIGN KEY (`quiz_id`) REFERENCES `quiz` (`quiz_id`) ON DELETE CASCADE;

--
-- Constraints for table `quiz_result`
--
ALTER TABLE `quiz_result`
  ADD CONSTRAINT `quiz_result_ibfk_1` FOREIGN KEY (`quiz_id`) REFERENCES `quiz` (`quiz_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `quiz_result_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE SET NULL;

--
-- Constraints for table `user_role`
--
ALTER TABLE `user_role`
  ADD CONSTRAINT `user_role_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `user_role_ibfk_2` FOREIGN KEY (`role_id`) REFERENCES `role` (`role_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
