export const CATEGORY_OPTIONS = [
  { id: 12, label: '관광지' },
  { id: 14, label: '문화시설' },
  { id: 15, label: '축제공연행사' },
  { id: 25, label: '여행코스' },
  { id: 28, label: '레포츠' },
  { id: 32, label: '숙박' },
  { id: 38, label: '쇼핑' },
  { id: 39, label: '음식점' },
] as const

export const EMOTION_OPTIONS = [
  {
    id: 1,
    label: '힐링/여유',
    icon: '🌿',
    theme: {
      main: 'text-green-700',
      subtle: 'bg-green-50',
      border: 'border-green-200',
    },
  },
  {
    id: 2,
    label: '신남/활기',
    icon: '🔥',
    theme: {
      main: 'text-orange-700',
      subtle: 'bg-orange-50',
      border: 'border-orange-200',
    },
  },
  {
    id: 3,
    label: '낭만/감성',
    icon: '💖',
    theme: {
      main: 'text-rose-700',
      subtle: 'bg-rose-50',
      border: 'border-rose-200',
    },
  },
  {
    id: 4,
    label: '성취감',
    icon: '🚩',
    theme: {
      main: 'text-blue-700',
      subtle: 'bg-blue-50',
      border: 'border-blue-200',
    },
  },
  {
    id: 5,
    label: '차분함/사색',
    icon: '☕',
    theme: {
      main: 'text-slate-700',
      subtle: 'bg-slate-50',
      border: 'border-slate-200',
    },
  },
  {
    id: 6,
    label: '경이로움',
    icon: '✨',
    theme: {
      main: 'text-purple-700',
      subtle: 'bg-purple-50',
      border: 'border-purple-200',
    },
  },
  {
    id: 7,
    label: '짜릿함/스릴',
    icon: '⚡',
    theme: {
      main: 'text-red-700',
      subtle: 'bg-red-50',
      border: 'border-red-200',
    },
  },
  {
    id: 8,
    label: '그리움/향수',
    icon: '🍂',
    theme: {
      main: 'text-stone-700',
      subtle: 'bg-stone-50',
      border: 'border-stone-200',
    },
  },
  {
    id: 9,
    label: '미식',
    icon: '🍽️',
    theme: {
      main: 'text-amber-700',
      subtle: 'bg-amber-50',
      border: 'border-amber-200',
    },
  },
] as const

export const SIDO_OPTIONS = [
  { code: 1, name: '서울', adminCode: '11' }, // 서울특별시
  { code: 2, name: '인천', adminCode: '28' }, // 인천광역시
  { code: 3, name: '대전', adminCode: '30' }, // 대전광역시
  { code: 4, name: '대구', adminCode: '27' }, // 대구광역시
  { code: 5, name: '광주', adminCode: '29' }, // 광주광역시
  { code: 6, name: '부산', adminCode: '26' }, // 부산광역시
  { code: 7, name: '울산', adminCode: '31' }, // 울산광역시
  { code: 8, name: '세종', adminCode: '36' }, // 세종특별자치시
  { code: 31, name: '경기', adminCode: '41' }, // 경기도
  { code: 32, name: '강원', adminCode: '42' }, // 강원특별자치도
  { code: 33, name: '충북', adminCode: '43' }, // 충청북도
  { code: 34, name: '충남', adminCode: '44' }, // 충청남도
  { code: 35, name: '경북', adminCode: '47' }, // 경상북도
  { code: 36, name: '경남', adminCode: '48' }, // 경상남도
  { code: 37, name: '전북', adminCode: '45' }, // 전북특별자치도
  { code: 38, name: '전남', adminCode: '46' }, // 전라남도
  { code: 39, name: '제주', adminCode: '50' }, // 제주특별자치도
] as const

export const GUGUN_OPTIONS = [
  // 서울(1)
  { code: 1, name: '강남구', sidoCode: 1 },
  { code: 2, name: '강동구', sidoCode: 1 },
  { code: 3, name: '강북구', sidoCode: 1 },
  { code: 4, name: '강서구', sidoCode: 1 },
  { code: 5, name: '관악구', sidoCode: 1 },
  { code: 6, name: '광진구', sidoCode: 1 },
  { code: 7, name: '구로구', sidoCode: 1 },
  { code: 8, name: '금천구', sidoCode: 1 },
  { code: 9, name: '노원구', sidoCode: 1 },
  { code: 10, name: '도봉구', sidoCode: 1 },
  { code: 11, name: '동대문구', sidoCode: 1 },
  { code: 12, name: '동작구', sidoCode: 1 },
  { code: 13, name: '마포구', sidoCode: 1 },
  { code: 14, name: '서대문구', sidoCode: 1 },
  { code: 15, name: '서초구', sidoCode: 1 },
  { code: 16, name: '성동구', sidoCode: 1 },
  { code: 17, name: '성북구', sidoCode: 1 },
  { code: 18, name: '송파구', sidoCode: 1 },
  { code: 19, name: '양천구', sidoCode: 1 },
  { code: 20, name: '영등포구', sidoCode: 1 },
  { code: 21, name: '용산구', sidoCode: 1 },
  { code: 22, name: '은평구', sidoCode: 1 },
  { code: 23, name: '종로구', sidoCode: 1 },
  { code: 24, name: '중구', sidoCode: 1 },
  { code: 25, name: '중랑구', sidoCode: 1 },

  // 인천(2)
  { code: 1, name: '강화군', sidoCode: 2 },
  { code: 2, name: '계양구', sidoCode: 2 },
  { code: 3, name: '미추홀구', sidoCode: 2 },
  { code: 4, name: '남동구', sidoCode: 2 },
  { code: 5, name: '동구', sidoCode: 2 },
  { code: 6, name: '부평구', sidoCode: 2 },
  { code: 7, name: '서구', sidoCode: 2 },
  { code: 8, name: '연수구', sidoCode: 2 },
  { code: 9, name: '옹진군', sidoCode: 2 },
  { code: 10, name: '중구', sidoCode: 2 },

  // 대전(3)
  { code: 1, name: '대덕구', sidoCode: 3 },
  { code: 2, name: '동구', sidoCode: 3 },
  { code: 3, name: '서구', sidoCode: 3 },
  { code: 4, name: '유성구', sidoCode: 3 },
  { code: 5, name: '중구', sidoCode: 3 },

  // 대구(4)
  { code: 1, name: '남구', sidoCode: 4 },
  { code: 2, name: '달서구', sidoCode: 4 },
  { code: 3, name: '달성군', sidoCode: 4 },
  { code: 4, name: '동구', sidoCode: 4 },
  { code: 5, name: '북구', sidoCode: 4 },
  { code: 6, name: '서구', sidoCode: 4 },
  { code: 7, name: '수성구', sidoCode: 4 },
  { code: 8, name: '중구', sidoCode: 4 },
  { code: 9, name: '군위군', sidoCode: 4 },

  // 광주(5)
  { code: 1, name: '광산구', sidoCode: 5 },
  { code: 2, name: '남구', sidoCode: 5 },
  { code: 3, name: '동구', sidoCode: 5 },
  { code: 4, name: '북구', sidoCode: 5 },
  { code: 5, name: '서구', sidoCode: 5 },

  // 부산(6)
  { code: 1, name: '강서구', sidoCode: 6 },
  { code: 2, name: '금정구', sidoCode: 6 },
  { code: 3, name: '기장군', sidoCode: 6 },
  { code: 4, name: '남구', sidoCode: 6 },
  { code: 5, name: '동구', sidoCode: 6 },
  { code: 6, name: '동래구', sidoCode: 6 },
  { code: 7, name: '부산진구', sidoCode: 6 },
  { code: 8, name: '북구', sidoCode: 6 },
  { code: 9, name: '사상구', sidoCode: 6 },
  { code: 10, name: '사하구', sidoCode: 6 },
  { code: 11, name: '서구', sidoCode: 6 },
  { code: 12, name: '수영구', sidoCode: 6 },
  { code: 13, name: '연제구', sidoCode: 6 },
  { code: 14, name: '영도구', sidoCode: 6 },
  { code: 15, name: '중구', sidoCode: 6 },
  { code: 16, name: '해운대구', sidoCode: 6 },

  // 울산(7)
  { code: 1, name: '중구', sidoCode: 7 },
  { code: 2, name: '남구', sidoCode: 7 },
  { code: 3, name: '동구', sidoCode: 7 },
  { code: 4, name: '북구', sidoCode: 7 },
  { code: 5, name: '울주군', sidoCode: 7 },

  // 세종(8)
  { code: 1, name: '세종시', sidoCode: 8 },

  // 경기도(31)
  { code: 1, name: '가평군', sidoCode: 31 },
  { code: 2, name: '고양시', sidoCode: 31 },
  { code: 3, name: '과천시', sidoCode: 31 },
  { code: 4, name: '광명시', sidoCode: 31 },
  { code: 5, name: '광주시', sidoCode: 31 },
  { code: 6, name: '구리시', sidoCode: 31 },
  { code: 7, name: '군포시', sidoCode: 31 },
  { code: 8, name: '김포시', sidoCode: 31 },
  { code: 9, name: '남양주시', sidoCode: 31 },
  { code: 10, name: '동두천시', sidoCode: 31 },
  { code: 11, name: '부천시', sidoCode: 31 },
  { code: 12, name: '성남시', sidoCode: 31 },
  { code: 13, name: '수원시', sidoCode: 31 },
  { code: 14, name: '시흥시', sidoCode: 31 },
  { code: 15, name: '안산시', sidoCode: 31 },
  { code: 16, name: '안성시', sidoCode: 31 },
  { code: 17, name: '안양시', sidoCode: 31 },
  { code: 18, name: '양주시', sidoCode: 31 },
  { code: 19, name: '양평군', sidoCode: 31 },
  { code: 20, name: '여주시', sidoCode: 31 },
  { code: 21, name: '연천군', sidoCode: 31 },
  { code: 22, name: '오산시', sidoCode: 31 },
  { code: 23, name: '용인시', sidoCode: 31 },
  { code: 24, name: '의왕시', sidoCode: 31 },
  { code: 25, name: '의정부시', sidoCode: 31 },
  { code: 26, name: '이천시', sidoCode: 31 },
  { code: 27, name: '파주시', sidoCode: 31 },
  { code: 28, name: '평택시', sidoCode: 31 },
  { code: 29, name: '포천시', sidoCode: 31 },
  { code: 30, name: '하남시', sidoCode: 31 },
  { code: 31, name: '화성시', sidoCode: 31 },

  // 강원특별자치도(32)
  { code: 1, name: '강릉시', sidoCode: 32 },
  { code: 2, name: '고성군', sidoCode: 32 },
  { code: 3, name: '동해시', sidoCode: 32 },
  { code: 4, name: '삼척시', sidoCode: 32 },
  { code: 5, name: '속초시', sidoCode: 32 },
  { code: 6, name: '양구군', sidoCode: 32 },
  { code: 7, name: '양양군', sidoCode: 32 },
  { code: 8, name: '영월군', sidoCode: 32 },
  { code: 9, name: '원주시', sidoCode: 32 },
  { code: 10, name: '인제군', sidoCode: 32 },
  { code: 11, name: '정선군', sidoCode: 32 },
  { code: 12, name: '철원군', sidoCode: 32 },
  { code: 13, name: '춘천시', sidoCode: 32 },
  { code: 14, name: '태백시', sidoCode: 32 },
  { code: 15, name: '평창군', sidoCode: 32 },
  { code: 16, name: '홍천군', sidoCode: 32 },
  { code: 17, name: '화천군', sidoCode: 32 },
  { code: 18, name: '횡성군', sidoCode: 32 },

  // 충청북도(33)
  { code: 1, name: '괴산군', sidoCode: 33 },
  { code: 2, name: '단양군', sidoCode: 33 },
  { code: 3, name: '보은군', sidoCode: 33 },
  { code: 4, name: '영동군', sidoCode: 33 },
  { code: 5, name: '옥천군', sidoCode: 33 },
  { code: 6, name: '음성군', sidoCode: 33 },
  { code: 7, name: '제천시', sidoCode: 33 },
  { code: 8, name: '진천군', sidoCode: 33 },
  { code: 9, name: '청원군', sidoCode: 33 },
  { code: 10, name: '청주시', sidoCode: 33 },
  { code: 11, name: '충주시', sidoCode: 33 },
  { code: 12, name: '증평군', sidoCode: 33 },

  // 충청남도(34)
  { code: 1, name: '공주시', sidoCode: 34 },
  { code: 2, name: '금산군', sidoCode: 34 },
  { code: 3, name: '논산시', sidoCode: 34 },
  { code: 4, name: '당진시', sidoCode: 34 },
  { code: 5, name: '보령시', sidoCode: 34 },
  { code: 6, name: '부여군', sidoCode: 34 },
  { code: 7, name: '서산시', sidoCode: 34 },
  { code: 8, name: '서천군', sidoCode: 34 },
  { code: 9, name: '아산시', sidoCode: 34 },
  { code: 11, name: '예산군', sidoCode: 34 },
  { code: 12, name: '천안시', sidoCode: 34 },
  { code: 13, name: '청양군', sidoCode: 34 },
  { code: 14, name: '태안군', sidoCode: 34 },
  { code: 15, name: '홍성군', sidoCode: 34 },
  { code: 16, name: '계룡시', sidoCode: 34 },

  // 경상북도(35)
  { code: 1, name: '경산시', sidoCode: 35 },
  { code: 2, name: '경주시', sidoCode: 35 },
  { code: 3, name: '고령군', sidoCode: 35 },
  { code: 4, name: '구미시', sidoCode: 35 },
  { code: 6, name: '김천시', sidoCode: 35 },
  { code: 7, name: '문경시', sidoCode: 35 },
  { code: 8, name: '봉화군', sidoCode: 35 },
  { code: 9, name: '상주시', sidoCode: 35 },
  { code: 10, name: '성주군', sidoCode: 35 },
  { code: 11, name: '안동시', sidoCode: 35 },
  { code: 12, name: '영덕군', sidoCode: 35 },
  { code: 13, name: '영양군', sidoCode: 35 },
  { code: 14, name: '영주시', sidoCode: 35 },
  { code: 15, name: '영천시', sidoCode: 35 },
  { code: 16, name: '예천군', sidoCode: 35 },
  { code: 17, name: '울릉군', sidoCode: 35 },
  { code: 18, name: '울진군', sidoCode: 35 },
  { code: 19, name: '의성군', sidoCode: 35 },
  { code: 20, name: '청도군', sidoCode: 35 },
  { code: 21, name: '청송군', sidoCode: 35 },
  { code: 22, name: '칠곡군', sidoCode: 35 },
  { code: 23, name: '포항시', sidoCode: 35 },

  // 경상남도(36)
  { code: 1, name: '거제시', sidoCode: 36 },
  { code: 2, name: '거창군', sidoCode: 36 },
  { code: 3, name: '고성군', sidoCode: 36 },
  { code: 4, name: '김해시', sidoCode: 36 },
  { code: 5, name: '남해군', sidoCode: 36 },
  { code: 6, name: '마산시', sidoCode: 36 },
  { code: 7, name: '밀양시', sidoCode: 36 },
  { code: 8, name: '사천시', sidoCode: 36 },
  { code: 9, name: '산청군', sidoCode: 36 },
  { code: 10, name: '양산시', sidoCode: 36 },
  { code: 12, name: '의령군', sidoCode: 36 },
  { code: 13, name: '진주시', sidoCode: 36 },
  { code: 14, name: '진해시', sidoCode: 36 },
  { code: 15, name: '창녕군', sidoCode: 36 },
  { code: 16, name: '창원시', sidoCode: 36 },
  { code: 17, name: '통영시', sidoCode: 36 },
  { code: 18, name: '하동군', sidoCode: 36 },
  { code: 19, name: '함안군', sidoCode: 36 },
  { code: 20, name: '함양군', sidoCode: 36 },
  { code: 21, name: '합천군', sidoCode: 36 },

  // 전북특별자치도(37)
  { code: 1, name: '고창군', sidoCode: 37 },
  { code: 2, name: '군산시', sidoCode: 37 },
  { code: 3, name: '김제시', sidoCode: 37 },
  { code: 4, name: '남원시', sidoCode: 37 },
  { code: 5, name: '무주군', sidoCode: 37 },
  { code: 6, name: '부안군', sidoCode: 37 },
  { code: 7, name: '순창군', sidoCode: 37 },
  { code: 8, name: '완주군', sidoCode: 37 },
  { code: 9, name: '익산시', sidoCode: 37 },
  { code: 10, name: '임실군', sidoCode: 37 },
  { code: 11, name: '장수군', sidoCode: 37 },
  { code: 12, name: '전주시', sidoCode: 37 },
  { code: 13, name: '정읍시', sidoCode: 37 },
  { code: 14, name: '진안군', sidoCode: 37 },

  // 전라남도(38)
  { code: 1, name: '강진군', sidoCode: 38 },
  { code: 2, name: '고흥군', sidoCode: 38 },
  { code: 3, name: '곡성군', sidoCode: 38 },
  { code: 4, name: '광양시', sidoCode: 38 },
  { code: 5, name: '구례군', sidoCode: 38 },
  { code: 6, name: '나주시', sidoCode: 38 },
  { code: 7, name: '담양군', sidoCode: 38 },
  { code: 8, name: '목포시', sidoCode: 38 },
  { code: 9, name: '무안군', sidoCode: 38 },
  { code: 10, name: '보성군', sidoCode: 38 },
  { code: 11, name: '순천시', sidoCode: 38 },
  { code: 12, name: '신안군', sidoCode: 38 },
  { code: 13, name: '여수시', sidoCode: 38 },
  { code: 16, name: '영광군', sidoCode: 38 },
  { code: 17, name: '영암군', sidoCode: 38 },
  { code: 18, name: '완도군', sidoCode: 38 },
  { code: 19, name: '장성군', sidoCode: 38 },
  { code: 20, name: '장흥군', sidoCode: 38 },
  { code: 21, name: '진도군', sidoCode: 38 },
  { code: 22, name: '함평군', sidoCode: 38 },
  { code: 23, name: '해남군', sidoCode: 38 },
  { code: 24, name: '화순군', sidoCode: 38 },

  // 제주도(39)
  { code: 1, name: '남제주군', sidoCode: 39 },
  { code: 2, name: '북제주군', sidoCode: 39 },
  { code: 3, name: '서귀포시', sidoCode: 39 },
  { code: 4, name: '제주시', sidoCode: 39 },
]
