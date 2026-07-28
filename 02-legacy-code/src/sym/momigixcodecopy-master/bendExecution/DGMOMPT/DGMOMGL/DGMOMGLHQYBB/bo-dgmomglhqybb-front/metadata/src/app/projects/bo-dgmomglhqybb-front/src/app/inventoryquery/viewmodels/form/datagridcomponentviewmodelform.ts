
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
        id: 'momAvailableStock',
        name: "{{momAvailableStock_527bb0e3_7ule}}",
        binding: 'momAvailableStock',
        updateOn: 'blur',
        defaultI18nValue: '可用库存',
    })
    momAvailableStock: FormControl;

    @NgFormControl({
        id: 'momOutBoundQuantity',
        name: "{{momOutBoundQuantity_bd059468_mc3f}}",
        binding: 'momOutBoundQuantity',
        updateOn: 'blur',
        defaultI18nValue: '待出库数量',
    })
    momOutBoundQuantity: FormControl;

    @NgFormControl({
        id: 'momPhysicallnventory',
        name: "{{momPhysicallnventory_d750876f_f0gk}}",
        binding: 'momPhysicallnventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
    })
    momPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momCollectibleQuantity',
        name: "{{momCollectibleQuantity_13236861_0x5x}}",
        binding: 'momCollectibleQuantity',
        updateOn: 'blur',
        defaultI18nValue: '可领用库存',
    })
    momCollectibleQuantity: FormControl;

    @NgFormControl({
        id: 'momwarehousename',
        name: "{{momwarehousename_05b0498a_3ayd}}",
        binding: 'momwarehousename',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momwarehousename: FormControl;

    @NgFormControl({
        id: 'mommaterialname',
        name: "{{mommaterialname_f54a4350_rvaf}}",
        binding: 'mommaterialname',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    mommaterialname: FormControl;

    @NgFormControl({
        id: 'mommaterialcode',
        name: "{{mommaterialcode_d81fd75a_ibtu}}",
        binding: 'mommaterialcode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    mommaterialcode: FormControl;

    @NgFormControl({
        id: 'momspecifications',
        name: "{{momspecifications_ac2a23a2_45zl}}",
        binding: 'momspecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momspecifications: FormControl;

    @NgFormControl({
        id: 'mommark',
        name: "{{mommark_c74a4a0c_gcwn}}",
        binding: 'mommark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    mommark: FormControl;

    @NgFormControl({
        id: 'momisspecialuse',
        name: "{{momisspecialuse_25607328_uom0}}",
        binding: 'momisspecialuse',
        updateOn: 'blur',
        defaultI18nValue: '是否专用',
    })
    momisspecialuse: FormControl;

    @NgFormControl({
        id: 'momunit',
        name: "{{momunit_2e50a0f0_mlu0}}",
        binding: 'momunit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momunit: FormControl;

}