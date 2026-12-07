const common = new Set(['password','password123','passwordpassword','123456','123456789','qwerty','letmein','welcome','admin','iloveyou']);
function evaluateSample(input) {
  const characters = Array.from(input);
  const length = characters.length;
  const listed = common.has(input.toLowerCase());
  let unit = '';
  for (let width = 1; width <= 3 && width * 2 <= length; width++) {
    if (length % width === 0 && characters.every((c,i) => c === characters[i % width])) {
      unit = characters.slice(0,width).join('');
      break;
    }
  }
  if (!input.trim()) return {rating:'Invalid',length,listed,unit,reason:'Enter a sample with at least one visible character.'};
  let rating = 'Strong', reason = 'This sample meets the length goal and passes the two pattern checks.';
  if (listed) {rating='Weak'; reason='This exact entry appears on the small classroom blocklist. Try a different phrase.';}
  else if (unit) {rating='Weak'; reason='One short block repeats from start to finish. Replace the repeated block with unrelated words.';}
  else if (length<12) {rating='Weak'; reason='This sample has fewer than 12 characters. Try a longer phrase.';}
  else if (length<15) {rating='Medium'; reason='The sample passes the pattern checks. Add an unrelated word to reach 15 characters.';}
  return {rating,length,listed,unit,reason};
}
const cases=[
 ['Empty input','','Invalid'],['Spaces only','   ','Invalid'],['Short mixed sample','Q7!m','Weak'],['11 characters','MapleSail42','Weak'],['12 characters','MapleSail427','Medium'],['14 characters','MapleSail427xy','Medium'],['15 characters','MapleSail427xyz','Strong'],['Common entry','password','Weak'],['Uppercase blocklist match','PASSWORD','Weak'],['Long blocklist match','passwordpassword','Weak'],['One-character repeat','aaaaaaaaaaaaaaaa','Weak'],['Two-character repeat','abababababababab','Weak'],['Three-character repeat','abcabcabcabcabc','Weak'],['Partial repeat','abcabcabcabcabX','Strong'],['Phrase with spaces','mint lake violin','Strong'],['Unicode length','🌙mint lake','Weak']
];
