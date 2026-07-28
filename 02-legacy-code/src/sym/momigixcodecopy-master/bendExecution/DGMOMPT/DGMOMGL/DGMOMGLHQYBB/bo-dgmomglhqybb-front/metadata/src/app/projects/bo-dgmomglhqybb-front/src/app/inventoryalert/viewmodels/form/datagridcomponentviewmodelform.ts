
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '库存明细',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momExpectedReplenishment',
        name: "{{momExpectedReplenishment_61358ac6_31q3}}",
        binding: 'momExpectedReplenishment',
        updateOn: 'blur',
        defaultI18nValue: '预计补货',
    })
    momExpectedReplenishment: FormControl;

    @NgFormControl({
        id: 'momPhysicallnventory',
        name: "{{momPhysicallnventory_ed88d8fa_aqls}}",
        binding: 'momPhysicallnventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
    })
    momPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momwarehousename',
        name: "{{momwarehousename_f1d99a87_67k9}}",
        binding: 'momwarehousename',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momwarehousename: FormControl;

    @NgFormControl({
        id: 'mommaterialname',
        name: "{{mommaterialname_c11d3ee3_uqp1}}",
        binding: 'mommaterialname',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    mommaterialname: FormControl;

    @NgFormControl({
        id: 'mommaterialcode',
        name: "{{mommaterialcode_cbebdfaa_gawp}}",
        binding: 'mommaterialcode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    mommaterialcode: FormControl;

    @NgFormControl({
        id: 'momspecifications',
        name: "{{momspecifications_1e288741_c0z7}}",
        binding: 'momspecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momspecifications: FormControl;

    @NgFormControl({
        id: 'mommark',
        name: "{{mommark_735d59b6_ufik}}",
        binding: 'mommark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    mommark: FormControl;

    @NgFormControl({
        id: 'momunit',
        name: "{{momunit_b3695989_w98n}}",
        binding: 'momunit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momunit: FormControl;

    @NgFormControl({
        id: 'upperlimitinventory',
        name: "{{upperlimitinventory_0b86efc1_64d9}}",
        binding: 'upperlimitinventory',
        updateOn: 'blur',
        defaultI18nValue: '库存上限',
    })
    upperlimitinventory: FormControl;

    @NgFormControl({
        id: 'lowerlimitinventory',
        name: "{{lowerlimitinventory_9af20390_4pt5}}",
        binding: 'lowerlimitinventory',
        updateOn: 'blur',
        defaultI18nValue: '库存下限',
    })
    lowerlimitinventory: FormControl;

}