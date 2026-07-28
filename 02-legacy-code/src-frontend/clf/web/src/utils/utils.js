
/**
 * 数据处理
 * @author echo.
 * @version 1.5.0
 **/
const utils = {
	// 格式化月份，确保两位数
	 formatMonth: function(num) {
        // 先转数字再补零，兼容字符串/数字类型的输入
        return Number(num).toString().padStart(2, '0');
     },
	// imageUrl 处理图片url
	imageUrl: function (id) {
		return "http://" + location.host +"/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +id
	},
	// 去除对象中字符串中多余的空格
	funtrim: function(queryVo) {
		 for (const key in queryVo) {
			if (typeof queryVo[key] == "string"){
			queryVo[key] = utils.trim(queryVo[key]);
			}
		}
		return queryVo
	},
	// 重置筛选条件
	resetForm: function (queryVo) {
		for (let key in queryVo) {
			if (Array.isArray(queryVo[key])) {
				queryVo[key] = [];
			} else if (typeof queryVo[key] === 'boolean') {
				queryVo[key] = false;
			} else {
				queryVo[key] = '';
			}
		}
		return queryVo
	},
	// 根据id获取index
	obtain_index: function (arrlist, id) {
		let index = arrlist.findIndex(item => item.id === id);
		return index
	},
	// 生成uuid
	generateuuid: function () {
		return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function (c) {
			var r = Math.random() * 16 | 0,
				v = c == 'x' ? r : (r & 0x3 | 0x8);
			return v.toString(16);
		});
	},
	// 获取本月最后一天
	getEndTime: function () {
		let date = new Date()
		let year = date.getFullYear()
		let month = date.getMonth() + 1
		// 这里传入的是整数时间，返回的是下个月的第一天，因为月份是0-11
		let nextMonthFirthDay = new Date(year, month, 1) // 下个月的第一天
		let oneDay = 1000 * 60 * 60 * 24 // 一天的时间毫秒数
		let endDay = new Date(nextMonthFirthDay - oneDay)
		let day = endDay.getDate() // 本月最后一天
		date.setDate(endDay.getDate()) // 将当前时间的日期设置成第一天
		// 这里传入的是字符串格式的时间，返回的是传入字符串的时间
		return date // 这里传入的是字符串
		return year + '年' + month + '月' + day + '日' // 这里传入的是字符串
	},
	// 获取本月第一天
	getStartTime: function () {
		let date = new Date()
		date.setDate(1) // 将当前时间的日期设置成第一天
		let year = date.getFullYear()  // 得到当前年份 
		let month = date.getMonth() + 1 // 得到当前月份（0-11月份，+1是当前月份）
		month = month > 10 ? month : '0' + month // 补零
		let day = date.getDate() // 得到当前天数，实际是本月第一天，因为前面setDate(1) 设置过了
		return date // 这里传入的是字符串
		return year + '年' + month + '月' + day + '日' // 这里传入的是字符串
	},
	// 格式化日期时间
	datachange: function (e, f,time) {
		if (e) {
			var dt = new Date(e);
		} else {
			var dt = new Date();
		}
		let year = dt.getFullYear();
		let month = (dt.getMonth() + 1).toString().padStart(2, '0');
		let date = dt.getDate().toString().padStart(2, '0');
		let hour = dt.getHours().toString().padStart(2, '0');
		let minute = dt.getMinutes().toString().padStart(2, '0');
		let second = dt.getSeconds().toString().padStart(2, '0');
		return `${year}-${month}-${date} ${hour}:${minute}:${second}`;
	},
	//   e 传过来的时间搓  f代表获取返回格式
	datachange2: function (e, f) {
		if (!e) {
			var dt = new Date();
		} else {
			var dt = new Date(e);
		}
		let year = dt.getFullYear();
		let month = (dt.getMonth() + 1).toString().padStart(2, '0');
		let date = dt.getDate().toString().padStart(2, '0');
		let hour = dt.getHours().toString().padStart(2, '0');
		let minute = dt.getMinutes().toString().padStart(2, '0');
		let second = dt.getSeconds().toString().padStart(2, '0');
		if (!f) {
			return `${year}-${month}-${date}`;
		} else {
			return `${year}${month}${date}`;
		}
	},
	datachange3: function (e, f) {
		if (e) {
			var dt = new Date(e);
		} else {
			var dt = new Date();
		}
		let year = dt.getFullYear();
		let month = (dt.getMonth() + 1).toString().padStart(2, '0');
		let date = dt.getDate().toString().padStart(2, '0');
		let hour = dt.getHours().toString().padStart(2, '0');
		let minute = dt.getMinutes().toString().padStart(2, '0');
		let second = dt.getSeconds().toString().padStart(2, '0');
		return `${year}/${month}/${date} ${hour}:${minute}:${second}`;
	},
	FormatTime: function (e,type) {
		if (e) {
			var dt = new Date(e);
			let year = dt.getFullYear();
			let month = (dt.getMonth() + 1).toString().padStart(2, '0');
			let date = dt.getDate().toString().padStart(2, '0');
			let hour = dt.getHours().toString().padStart(2, '0');
			let minute = dt.getMinutes().toString().padStart(2, '0');
			let second = dt.getSeconds().toString().padStart(2, '0');
			if(type==1){
				return `${year}-${month}`;
			}else{
				return `${year}-${month}-${date} ${hour}:${minute}`;
			}
		} else {
			return ''
		}
	},
	//去空格
	trim: function (value) {
		return value.replace(/(^\s*)|(\s*$)/g, "");
	},
	//内容替换
	replaceAll: function (text, repstr, newstr) {
		return text.replace(new RegExp(repstr, "gm"), newstr);
	},
	//格式化手机号码
	formatNumber: function (num) {
		return num.length === 11 ? num.replace(/^(\d{3})\d{4}(\d{4})$/, '$1****$2') : num;
	},
	//金额格式化
	rmoney: function (money) {
		return parseFloat(money).toFixed(2).toString().split('').reverse().join('').replace(/(\d{3})/g, '$1,').replace(
			/\,$/, '').split('').reverse().join('');
	},
	//时间戳转换成日期时间
	js_date_time: function (unixtime) {
		var date = new Date(unixtime);
		var y = date.getFullYear();
		var m = date.getMonth() + 1;
		m = m < 10 ? ('0' + m) : m;
		var d = date.getDate();
		d = d < 10 ? ('0' + d) : d;
		var h = date.getHours();
		h = h < 10 ? ('0' + h) : h;
		var minute = date.getMinutes();
		var second = date.getSeconds();
		minute = minute < 10 ? ('0' + minute) : minute;
		second = second < 10 ? ('0' + second) : second;
		return y + '-' + m + '-' + d + ' ' + h + ':' + minute + ':' + second;//年月日时分秒
		//   return y + '/' + m + '/' + d;

	},
	// 获取当前啊日期
	getTime: function () {
		var date = new Date(),
			year = date.getFullYear(),
			month = date.getMonth() + 1,
			day = date.getDate(),
			hour = date.getHours() < 10 ? "0" + date.getHours() : date.getHours(),
			minute = date.getMinutes() < 10 ? "0" + date.getMinutes() : date.getMinutes(),
			second = date.getSeconds() < 10 ? "0" + date.getSeconds() : date.getSeconds();
		month >= 1 && month <= 9 ? (month = "0" + month) : "";
		day >= 0 && day <= 9 ? (day = "0" + day) : "";
		var timer = year + '-' + month + '-' + day + ' ' + hour + ':' + minute + ':' + second;
		return timer;
	},
	//日期格式化
	formatDate: function (formatStr, fdate) {
		if (fdate) {
			if (~fdate.indexOf('.')) {
				fdate = fdate.substring(0, fdate.indexOf('.'));
			}
			fdate = fdate.toString().replace('T', ' ').replace(/\-/g, '/');
			var fTime, fStr = 'ymdhis';
			if (!formatStr)
				formatStr = "y-m-d h:i:s";
			if (fdate)
				fTime = new Date(fdate);
			else
				fTime = new Date();
			var month = fTime.getMonth() + 1;
			var day = fTime.getDate();
			var hours = fTime.getHours();
			var minu = fTime.getMinutes();
			var second = fTime.getSeconds();
			month = month < 10 ? '0' + month : month;
			day = day < 10 ? '0' + day : day;
			hours = hours < 10 ? ('0' + hours) : hours;
			minu = minu < 10 ? '0' + minu : minu;
			second = second < 10 ? '0' + second : second;
			var formatArr = [
				fTime.getFullYear().toString(),
				month.toString(),
				day.toString(),
				hours.toString(),
				minu.toString(),
				second.toString()
			]
			for (var i = 0; i < formatArr.length; i++) {
				formatStr = formatStr.replace(fStr.charAt(i), formatArr[i]);
			}
			return formatStr;
		} else {
			return "";
		}
	},
	rgbToHex: function (r, g, b) {
		return "#" + utils.toHex(r) + utils.toHex(g) + utils.toHex(b)
	},
	toHex: function (n) {
		n = parseInt(n, 10);
		if (isNaN(n)) return "00";
		n = Math.max(0, Math.min(n, 255));
		return "0123456789ABCDEF".charAt((n - n % 16) / 16) +
			"0123456789ABCDEF".charAt(n % 16);
	},
	hexToRgb(hex) {
		let result = /^#?([a-f\d]{2})([a-f\d]{2})([a-f\d]{2})$/i.exec(hex);
		return result ? {
			r: parseInt(result[1], 16),
			g: parseInt(result[2], 16),
			b: parseInt(result[3], 16)
		} : null;
	}
}

export default {
	formatMonth: utils.formatMonth, //格式化月份，确保两位数
	funtrim:utils.funtrim, //去除对象中字符串中多余的空格
	datachange3:utils.datachange3, //2025/9/22
	resetForm: utils.resetForm,  //重置筛选条件
	generateuuid: utils.generateuuid,  //生成uuid
	trim: utils.trim,  //去空格
	replaceAll: utils.replaceAll,
	formatNumber: utils.formatNumber,
	rmoney: utils.rmoney,
	formatDate: utils.formatDate,
	rgbToHex: utils.rgbToHex,
	hexToRgb: utils.hexToRgb,
	js_date_time: utils.js_date_time,  //时间戳转换成日期时间
	getTime: utils.getTime,
	datachange: utils.datachange,
	datachange2: utils.datachange2,
	getStartTime: utils.getStartTime, //获取本月第一天
	FormatTime: utils.FormatTime,
	getEndTime: utils.getEndTime,  //getEndTime
	obtain_index: utils.obtain_index,  //根据id获取下标
	imageUrl: utils.imageUrl,  //处理图片url
}
