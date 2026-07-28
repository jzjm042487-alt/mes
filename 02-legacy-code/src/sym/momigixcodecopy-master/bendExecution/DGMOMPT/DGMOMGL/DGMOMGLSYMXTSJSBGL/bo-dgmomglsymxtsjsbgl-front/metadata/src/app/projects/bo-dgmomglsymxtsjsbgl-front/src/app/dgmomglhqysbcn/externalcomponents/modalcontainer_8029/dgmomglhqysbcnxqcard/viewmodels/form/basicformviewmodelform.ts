
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备产能详情',
    enableValidate: true
})

@Injectable()
export class Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'mominfoCode_f476b6ee_9bo0',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_mominfoCode_f476b6ee_9bo0}}",
        binding: 'mominfoCode',
        updateOn: 'blur',
        defaultI18nValue: '设备编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    mominfoCode: FormControl;

    @NgFormControl({
        id: 'momInfoName_285cd982_fv9e',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momInfoName_285cd982_fv9e}}",
        binding: 'momInfoName',
        updateOn: 'blur',
        defaultI18nValue: '设备名字',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInfoName: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial1_da3aa821_4ywv',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momInfoMaterial1_da3aa821_4ywv}}",
        binding: 'momInfoMaterial1',
        updateOn: 'blur',
        defaultI18nValue: '材质1',
    })
    momInfoMaterial1: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial12_b8bed707_mh06',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momInfoMaterial12_b8bed707_mh06}}",
        binding: 'momInfoMaterial12',
        updateOn: 'blur',
        defaultI18nValue: '材质2',
    })
    momInfoMaterial12: FormControl;

    @NgFormControl({
        id: 'momWalkThickness1_e377a112_ysco',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness1_e377a112_ysco}}",
        binding: 'momWalkThickness1',
        updateOn: 'blur',
        defaultI18nValue: '壁厚下限1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWalkThickness1: FormControl;

    @NgFormControl({
        id: 'momWalkThickness2_fd996985_n6qa',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness2_fd996985_n6qa}}",
        binding: 'momWalkThickness2',
        updateOn: 'blur',
        defaultI18nValue: '壁厚下限2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWalkThickness2: FormControl;

    @NgFormControl({
        id: 'momDiameter1_7b6251fb_5mlw',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter1_7b6251fb_5mlw}}",
        binding: 'momDiameter1',
        updateOn: 'blur',
        defaultI18nValue: '直径下限1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDiameter1: FormControl;

    @NgFormControl({
        id: 'momDiameter2_fe3b44b5_c5kd',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter2_fe3b44b5_c5kd}}",
        binding: 'momDiameter2',
        updateOn: 'blur',
        defaultI18nValue: '直径下限2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDiameter2: FormControl;

    @NgFormControl({
        id: 'momBendingRa_3f579a9c_isnx',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momBendingRa_3f579a9c_isnx}}",
        binding: 'momBendingRa',
        updateOn: 'blur',
        defaultI18nValue: '弯曲半径',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBendingRa: FormControl;

    @NgFormControl({
        id: 'momBendingAn_ad52bc6f_gkwy',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momBendingAn_ad52bc6f_gkwy}}",
        binding: 'momBendingAn',
        updateOn: 'blur',
        defaultI18nValue: '弯曲角度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBendingAn: FormControl;

    @NgFormControl({
        id: 'momStatisticalDi_2e38df15_rg80',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momStatisticalDi_2e38df15_rg80}}",
        binding: 'momStatisticalDi',
        updateOn: 'blur',
        defaultI18nValue: '节拍维度',
    })
    momStatisticalDi: FormControl;

    @NgFormControl({
        id: 'momTactTime_affb21e2_hv4k',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momTactTime_affb21e2_hv4k}}",
        binding: 'momTactTime',
        updateOn: 'blur',
        defaultI18nValue: '节拍上下限下限',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTactTime: FormControl;

    @NgFormControl({
        id: 'momWorkOrder_2811bd8e_y3vh',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momWorkOrder_2811bd8e_y3vh}}",
        binding: 'momWorkOrder',
        updateOn: 'blur',
        defaultI18nValue: '工序',
    })
    momWorkOrder: FormControl;

    @NgFormControl({
        id: 'momWalkThickness1UP_617f36c3_l2pw',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness1UP_617f36c3_l2pw}}",
        binding: 'momWalkThickness1UP',
        updateOn: 'blur',
        defaultI18nValue: '壁厚上限1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWalkThickness1UP: FormControl;

    @NgFormControl({
        id: 'momWalkThickness2UP_7caec150_pxc0',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momWalkThickness2UP_7caec150_pxc0}}",
        binding: 'momWalkThickness2UP',
        updateOn: 'blur',
        defaultI18nValue: '壁厚上限2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWalkThickness2UP: FormControl;

    @NgFormControl({
        id: 'momDiameter1UP_b2d66cb8_hfsn',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter1UP_b2d66cb8_hfsn}}",
        binding: 'momDiameter1UP',
        updateOn: 'blur',
        defaultI18nValue: '直径上限1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDiameter1UP: FormControl;

    @NgFormControl({
        id: 'momDiameter2UP_2d06cc2c_02m4',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momDiameter2UP_2d06cc2c_02m4}}",
        binding: 'momDiameter2UP',
        updateOn: 'blur',
        defaultI18nValue: '直径上限2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDiameter2UP: FormControl;

    @NgFormControl({
        id: 'momTactTimeUP_3e58b40d_0avw',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momTactTimeUP_3e58b40d_0avw}}",
        binding: 'momTactTimeUP',
        updateOn: 'blur',
        defaultI18nValue: '节拍上下限上限',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTactTimeUP: FormControl;

    @NgFormControl({
        id: 'momMaximumlen1_f8409be9_b8sy',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momMaximumlen1_f8409be9_b8sy}}",
        binding: 'momMaximumlen1',
        updateOn: 'blur',
        defaultI18nValue: '长度上限1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaximumlen1: FormControl;

    @NgFormControl({
        id: 'momMaximumlen2_13cb6ef3_gh8s',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momMaximumlen2_13cb6ef3_gh8s}}",
        binding: 'momMaximumlen2',
        updateOn: 'blur',
        defaultI18nValue: '长度上限2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaximumlen2: FormControl;

    @NgFormControl({
        id: 'momMinimumlen1_2c7308eb_ddbr',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momMinimumlen1_2c7308eb_ddbr}}",
        binding: 'momMinimumlen1',
        updateOn: 'blur',
        defaultI18nValue: '长度下限1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMinimumlen1: FormControl;

    @NgFormControl({
        id: 'momMinimumlen2_84772be2_vgag',
        name: "{{modalcontainer_8029_dgmomglhqysbcnxqcard_momMinimumlen2_84772be2_vgag}}",
        binding: 'momMinimumlen2',
        updateOn: 'blur',
        defaultI18nValue: '长度下限2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMinimumlen2: FormControl;

}